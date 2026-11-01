const ORDERS_URL = rtrim(process.env.ORDERS_URL || 'http://orders:8000/api/v1', '/');

function rtrim(str, charlist) {
  return str.replace(new RegExp(`[${charlist}]+$`), '');
}

const OrdersClient = {
  async getOrder(orderId, bearerToken) {
    try {
      const res = await fetch(`${ORDERS_URL}/orders/${orderId}`, {
        headers: {
          'Authorization': bearerToken,
          'Accept': 'application/json'
        }
      });
      if (res.status === 404) return null;
      if (!res.ok) throw new Error(`Error al consultar orden: ${res.status}`);
      return await res.json();
    } catch (err) {
      console.error('[ordersClient] error:', err.message);
      throw err;
    }
  },

  async updateOrderStatus(orderId, status, bearerToken) {
    try {
      const res = await fetch(`${ORDERS_URL}/orders/${orderId}/status`, {
        method: 'PATCH',
        headers: {
          'Authorization': bearerToken,
          'Content-Type': 'application/json',
          'Accept': 'application/json'
        },
        body: JSON.stringify({ status })
      });
      if (!res.ok) {
        const errData = await res.json().catch(() => ({}));
        throw new Error(errData.message || `Error al actualizar estado en orders: ${res.status}`);
      }
      return await res.json();
    } catch (err) {
      console.error('[ordersClient updateStatus] error:', err.message);
      throw err;
    }
  }
};

module.exports = OrdersClient;