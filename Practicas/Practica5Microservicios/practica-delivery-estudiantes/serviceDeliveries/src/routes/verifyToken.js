const jwt = require('jsonwebtoken');
const SECRET = process.env.JWT_SECRET || 'deliverySucre2026superSecreto';

function verifyToken(req, res, next) {
  const header = req.headers['authorization'];
  if (!header || !header.startsWith('Bearer ')) {
    return res.status(401).json({ auth: false, message: 'Token no proporcionado' });
  }
  const token = header.substring(7);
  try {
    req.user = jwt.verify(token, SECRET);
    next();
  } catch (err) {
    return res.status(401).json({ auth: false, message: 'Token invalido o expirado' });
  }
}

function requireRole(...roles) {
  return (req, res, next) => {
    if (!roles.includes(req.user.role)) {
      return res.status(403).json({ message: `Se requiere rol: ${roles.join(' o ')}` });
    }
    next();
  };
}

module.exports = { verifyToken, requireRole };