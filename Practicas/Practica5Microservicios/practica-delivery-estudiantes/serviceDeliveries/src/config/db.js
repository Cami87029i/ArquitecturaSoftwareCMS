const { Pool } = require('pg');

const pool = new Pool({
  host: process.env.PG_HOST || 'localhost',
  port: Number(process.env.PG_PORT) || 5432,
  user: process.env.PG_USER || 'delivery',
  password: process.env.PG_PASSWORD || 'delivery123',
  database: process.env.PG_DATABASE || 'bd_entregas',
});

pool.connect()
  .then(client => {
    console.log(`[deliveries] conectado a PostgreSQL en ${process.env.PG_HOST}:${process.env.PG_PORT}/${process.env.PG_DATABASE}`);
    client.release();
  })
  .catch(err => console.error('[deliveries] error al conectar a PostgreSQL:', err.message));

module.exports = pool;