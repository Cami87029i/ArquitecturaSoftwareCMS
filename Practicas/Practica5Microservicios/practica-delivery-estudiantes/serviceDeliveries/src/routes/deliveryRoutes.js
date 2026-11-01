const router = require('express').Router();
const Delivery = require('../models/delivery');
const OrdersClient = require('../config/ordersClient');
const { verifyToken, requireRole } = require('./verifyToken');

// GET /api/v1/deliveries
router.get('/', verifyToken, requireRole('admin', 'repartidor'), async (req, res) => {
  try {
    const { status } = req.query;
    const filter = {};
    if (status) filter.status = status;

    if (req.user.role === 'repartidor') {
      filter.courier_id = req.user.id;
    }

    const deliveries = await Delivery.findAll(filter);
    res.json(deliveries);
  } catch (err) {
    res.status(500).json({ message: 'Error al listar entregas', error: err.message });
  }
});

// GET /api/v1/deliveries/order/:orderId
router.get('/order/:orderId', verifyToken, async (req, res) => {
  try {
    const delivery = await Delivery.findByOrderId(req.params.orderId);
    if (!delivery) return res.status(404).json({ message: 'Entrega no encontrada para este pedido' });
    res.json(delivery);
  } catch (err) {
    res.status(500).json({ message: 'Error al buscar entrega', error: err.message });
  }
});

// GET /api/v1/deliveries/:id
router.get('/:id', verifyToken, async (req, res) => {
  try {
    const delivery = await Delivery.findById(req.params.id);
    if (!delivery) return res.status(404).json({ message: 'Entrega no encontrada' });

    let orderData = null;
    try {
      orderData = await OrdersClient.getOrder(delivery.order_id, req.headers['authorization']);
    } catch (e) {
      // Ignora si falla la consulta externa o la adjunta como null
    }

    res.json({ ...delivery, order: orderData });
  } catch (err) {
    res.status(500).json({ message: 'Error al obtener la entrega', error: err.message });
  }
});

// POST /api/v1/deliveries (Solo admin)
router.post('/', verifyToken, requireRole('admin'), async (req, res) => {
  try {
    const { order_id, courier_id, courier_name, notes } = req.body;
    if (!order_id || !courier_id || !courier_name) {
      return res.status(400).json({ message: 'order_id, courier_id y courier_name son obligatorios' });
    }

    // Verificar si ya existe entrega para este pedido
    const existing = await Delivery.findByOrderId(order_id);
    if (existing) {
      return res.status(409).json({ message: 'El pedido ya tiene una entrega asignada' });
    }

    // Consultar el pedido a Laravel
    const order = await OrdersClient.getOrder(order_id, req.headers['authorization']);
    if (!order) {
      return res.status(404).json({ message: 'El pedido no existe' });
    }

    if (order.status !== 'confirmado' && order.status !== 'en_preparacion') {
      return res.status(409).json({ message: `El pedido está en estado '${order.status}', debe estar confirmado o en_preparacion` });
    }

    const delivery = await Delivery.create({ order_id, courier_id, courier_name, notes });
    res.status(201).json(delivery);
  } catch (err) {
    if (err.code === '23505') return res.status(409).json({ message: 'El pedido ya tiene una entrega asignada' });
    res.status(500).json({ message: 'Error al crear la entrega', error: err.message });
  }
});

// PUT /api/v1/deliveries/:id/status
router.put('/:id/status', verifyToken, requireRole('admin', 'repartidor'), async (req, res) => {
  try {
    const { status } = req.body;
    const validStatuses = ['recogido', 'en_camino', 'entregado'];
    if (!validStatuses.includes(status)) {
      return res.status(400).json({ message: 'Estado inválido. Debe ser recogido, en_camino o entregado' });
    }

    const delivery = await Delivery.findById(req.params.id);
    if (!delivery) return res.status(404).json({ message: 'Entrega no encontrada' });

    if (req.user.role === 'repartidor' && delivery.courier_id !== req.user.id) {
      return res.status(403).json({ message: 'No autorizado para modificar esta entrega' });
    }

    // Regla de progresión de estados
    const flow = { 'asignado': 1, 'recogido': 2, 'en_camino': 3, 'entregado': 4 };
    if (flow[status] <= flow[delivery.status]) {
      return res.status(409).json({ message: `No se puede retroceder o repetir el estado de '${delivery.status}' a '${status}'` });
    }

    // Actualizar estado en deliveries
    const updated = await Delivery.updateStatus(delivery.id, status);

    // Propagar estado hacia orders (Laravel)
    let orderSync = { ok: false };
    try {
      // Si el estado es recogido o en_camino, el pedido pasa a en_camino. Si es entregado, pasa a entregado.
      const targetOrderState = (status === 'entregado') ? 'entregado' : 'en_camino';
      await OrdersClient.updateOrderStatus(delivery.order_id, targetOrderState, req.headers['authorization']);
      orderSync.ok = true;
    } catch (e) {
      orderSync.error = e.message;
    }

    res.json({ ...updated, orderSync });
  } catch (err) {
    res.status(500).json({ message: 'Error al actualizar estado de entrega', error: err.message });
  }
});

// DELETE /api/v1/deliveries/:id (Solo admin)
router.delete('/:id', verifyToken, requireRole('admin'), async (req, res) => {
  try {
    const ok = await Delivery.remove(req.params.id);
    if (!ok) return res.status(404).json({ message: 'Entrega no encontrada' });
    res.json({ success: true, message: 'Entrega eliminada', id: Number(req.params.id) });
  } catch (err) {
    res.status(500).json({ message: 'Error al eliminar entrega', error: err.message });
  }
});

module.exports = router;
