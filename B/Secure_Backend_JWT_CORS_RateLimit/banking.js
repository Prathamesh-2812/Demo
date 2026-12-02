const express = require('express');
const cors = require('cors');
const rateLimit = require('express-rate-limit');
const jwt = require('jsonwebtoken');

const app = express();
const PORT = 3000;
const JWT_SECRET = 'secure_api_secret_key_2026';

app.use(cors({
    origin: '*',
    methods: ['GET', 'POST', 'PUT', 'DELETE'],
    allowedHeaders: ['Content-Type', 'Authorization']
}));

app.use(express.json());

const limiter = rateLimit({
    windowMs: 1 * 60 * 1000,
    max: 15,
    message: {
        success: false,
        statusCode: 429,
        error: 'Too Many Requests',
        message: 'Rate limit exceeded: You have made too many requests. Please try again after 1 minute.'
    },
    standardHeaders: true,
    legacyHeaders: false
});

app.use(limiter);

function verifyToken(req, res, next) {
    const authHeader = req.headers['authorization'];
    const token = authHeader && authHeader.split(' ')[1];
    if (!token) {
        return res.status(401).json({ success: false, message: 'Access Denied: Missing Bearer Token' });
    }
    jwt.verify(token, JWT_SECRET, (err, decoded) => {
        if (err) {
            return res.status(403).json({ success: false, message: 'Invalid or Expired Token' });
        }
        req.user = decoded;
        next();
    });
}

app.post('/api/login', (req, res) => {
    const { username, password } = req.body;
    if (!username || !password) {
        return res.status(400).json({ message: 'Username and password required' });
    }
    const token = jwt.sign({ username, entity: 'Banking' }, JWT_SECRET, { expiresIn: '1h' });
    res.status(200).json({ success: true, message: 'Banking Login successful', token });
});

app.get('/api/banking/profile', verifyToken, (req, res) => {
    res.status(200).json({
        success: true,
        message: 'Secure Banking API accessed successfully',
        securityFeatures: {
            corsEnabled: true,
            rateLimiterActive: 'Max 15 requests / min',
            jwtVerified: true
        },
        user: req.user
    });
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Security: CORS enabled, Rate Limiter (15 req/min), JWT Protection`);
    console.log(`Login:     POST http://localhost:${PORT}/api/login`);
    console.log(`Protected: GET  http://localhost:${PORT}/api/banking/profile`);
});
