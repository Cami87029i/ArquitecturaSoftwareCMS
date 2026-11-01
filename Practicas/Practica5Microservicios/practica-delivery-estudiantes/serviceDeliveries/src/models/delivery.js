const pool = require('../config/db');

const Delivery = {
  async findAll({ status, courier_id }) {
    let sql = 'SELECT * FROM deliveries WHERE 1=1';
    const params = [];
    if (status) {
      params.push(status);
      sql += ` AND status = $${params.length}`;
    }
    if (courier_id) {
      params.push(courier_id);
      sql += ` AND courier_id = $${params.length}`;
    }
    sql += ' ORDER BY assigned_at DESC';
    const { rows } = await pool.query(sql, params);
    return rows;
  },

  async findById(id) {
    const { rows } = await pool.query('SELECT * FROM deliveries WHERE id = $1', [id]);
    return rows[0] || null;
  },

  async findByOrderId(orderId) {
    const { rows } = await pool.query('SELECT * FROM deliveries WHERE order_id = $1', [orderId]);
    return rows[0] || null;
  },

  async create({ order_id, courier_id, courier_name, notes }) {
    const query = `
      INSERT INTO deliveries (order_id, courier_id, courier_name, notes, status, assigned_at)
      VALUES ($1, $2, $3, $4, 'asignado', NOW())
      RETURNING *;
    `;
    const { rows } = await pool.query(query, [order_id, courier_id, courier_name, notes || null]);
    return rows[0];
  },

  async updateStatus(id, newStatus) {
    let query = '';
    const params = [newStatus, id];
    if (newStatus === 'entregado') {
      query = `UPDATE deliveries SET status = $1, delivered_at = NOW() WHERE id = $2 RETURNING *;`;
    } else {
      query = `UPDATE deliveries SET status = $1 WHERE id = $2 RETURNING *;`;
    }
    const { rows } = await pool.query(query, params);
    return rows[0] || null;
  },

  async remove(id) {
    const { rowCount } = await pool.query('DELETE FROM deliveries WHERE id = $1', [id]);
    return rowCount > 0;
  }
};

module.exports = Delivery;