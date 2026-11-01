require('dotenv').config();
const express = require('express');
require('./config/db');
const deliveryRoutes = require('./routes/deliveryRoutes');

const app = express();
app.set('port', process.env.PORT || 3004);

app.use(express.json());
app.use((req, res, next) => {
  console.log(`[deliveries] ${req.method} ${req.originalUrl}`);
  next();
});

app.use('/api/v1/deliveries', deliveryRoutes);

app.use((req, res) => res.status(404).json({ message: 'Ruta no encontrada en deliveries' }));

app.listen(app.get('port'), () => {
  console.log(`[deliveries] servidor escuchando en el puerto ${app.get('port')}`);
});