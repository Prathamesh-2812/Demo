const express = require('express');
const mongoose = require('mongoose');
const jwt = require('jsonwebtoken');
const app = express();
const PORT = 3000;
const JWT_SECRET = 'my_super_secret_jwt_key_2026';

app.use(express.json());

const MONGO_URI = 'mongodb://127.0.0.1:27017/collegeDB';
mongoose.connect(MONGO_URI)
    .then(() => console.log('✅ Connected to MongoDB'))
    .catch(err => console.log('⚠️ MongoDB connection warning: ' + err.message));

const userSchema = new mongoose.Schema({
    name: { type: String, required: true },
    email: { type: String, required: true, unique: true },
    password: { type: String, required: true }
});

const User = mongoose.model('EmployeeJWT', userSchema, 'employee_jwt');

// -------------------------------------------------------------
// AUTHENTICATION MIDDLEWARE (Bearer Token & 1h Expiration)
// -------------------------------------------------------------
function authenticateToken(req, res, next) {
    const authHeader = req.headers['authorization'];
    // Expected format: Bearer <TOKEN>
    const token = authHeader && authHeader.split(' ')[1];

    if (!token) {
        return res.status(401).json({
            success: false,
            message: 'Access Denied: Missing Bearer Token in Authorization header'
        });
    }

    jwt.verify(token, JWT_SECRET, (err, user) => {
        if (err) {
            return res.status(403).json({
                success: false,
                message: 'Invalid or Expired Token'
            });
        }
        req.user = user;
        next();
    });
}

// 1. POST /api/register
app.post('/api/register', async (req, res) => {
    try {
        const { name, email, password } = req.body;
        const exists = await User.findOne({ email });
        if (exists) return res.status(400).json({ message: 'Email already exists' });

        const newUser = new User({ name, email, password });
        await newUser.save();
        res.status(201).json({ success: true, message: 'Employee registered successfully' });
    } catch (e) {
        res.status(400).json({ message: e.message });
    }
});

// 2. POST /api/login - Generates JWT Token with 1-hour expiration
app.post('/api/login', async (req, res) => {
    try {
        const { email, password } = req.body;
        const user = await User.findOne({ email, password });
        if (!user) {
            return res.status(401).json({ message: 'Invalid credentials' });
        }

        // Generate JWT Token (1 hour expiration)
        const token = jwt.sign(
            { id: user._id, email: user.email, name: user.name, role: 'Employee' },
            JWT_SECRET,
            { expiresIn: '1h' }
        );

        res.status(200).json({
            success: true,
            message: 'Login successful',
            tokenType: 'Bearer',
            expiresIn: '1 hour',
            token: token
        });
    } catch (e) {
        res.status(500).json({ message: e.message });
    }
});

// 3. Protected Profile API
app.get('/api/employees/profile', authenticateToken, async (req, res) => {
    res.status(200).json({
        success: true,
        message: 'Protected Profile Access Granted',
        userData: req.user,
        serverTime: new Date().toISOString()
    });
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Protected Route: GET http://localhost:${PORT}/api/employees/profile`);
});
