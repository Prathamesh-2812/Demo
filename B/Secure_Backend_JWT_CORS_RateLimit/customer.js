const express = require('express');
const cors = require('cors');
const rateLimit = require('express-rate-limit');
const jwt = require('jsonwebtoken');

const app = express();
const PORT = 3000;
const JWT_SECRET = 'secure_api_secret_key_2026';

// 1. CORS Configuration (Allows cross-origin requests securely)
app.use(cors({
    origin: '*',
    methods: ['GET', 'POST', 'PUT', 'DELETE'],
    allowedHeaders: ['Content-Type', 'Authorization']
}));

app.use(express.json());

// 2. Rate Limiting Configuration (Restrict repeated requests)
// Allows maximum 15 requests per 1 minute window per IP
const limiter = rateLimit({
    windowMs: 1 * 60 * 1000, // 1 minute
    max: 15, // limit each IP to 15 requests per windowMs
    message: {
        success: false,
        statusCode: 429,
        error: 'Too Many Requests',
        message: 'Rate limit exceeded: You have made too many requests. Please try again after 1 minute.'
    },
    standardHeaders: true,
    legacyHeaders: false
});

// Apply rate limiter to all requests
app.use(limiter);

// 3. JWT Authentication Middleware
function verifyToken(req, res, next) {
    const authHeader = req.headers['authorization'];
    const token = authHeader && authHeader.split(' ')[1];

    if (!token) {
        return res.status(401).json({
            success: false,
            message: 'Access Denied: Missing Bearer Token'
        });
    }

    jwt.verify(token, JWT_SECRET, (err, decoded) => {
        if (err) {
            return res.status(403).json({
                success: false,
                message: 'Invalid or Expired Token'
            });
        }
        req.user = decoded;
        next();
    });
}

// Login Endpoint to get JWT Token
app.post('/api/login', (req, res) => {
    const { username, password } = req.body;
    if (!username || !password) {
        return res.status(400).json({ message: 'Username and password required' });
    }

    // Issue Token (expires in 1h)
    const token = jwt.sign({ username, entity: 'Customer' }, JWT_SECRET, { expiresIn: '1h' });
    res.status(200).json({
        success: true,
        message: 'Customer Login successful',
        token: token
    });
});

// 4. Protected Secure API
app.get('/api/customers/profile', verifyToken, (req, res) => {
    res.status(200).json({
        success: true,
        message: 'Secure Customer API accessed successfully',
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
    console.log(`Protected: GET  http://localhost:${PORT}/api/customers/profile`);
});
