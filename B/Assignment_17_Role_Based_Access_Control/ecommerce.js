const express = require('express');
const mongoose = require('mongoose');
const jwt = require('jsonwebtoken');
const app = express();
const PORT = 3000;
const JWT_SECRET = 'rbac_secret_key_2026';

app.use(express.json());

const MONGO_URI = 'mongodb://127.0.0.1:27017/collegeDB';
mongoose.connect(MONGO_URI)
    .then(() => console.log('✅ Connected to MongoDB'))
    .catch(err => console.log('⚠️ MongoDB warning: ' + err.message));

const userSchema = new mongoose.Schema({
    name: { type: String, required: true },
    email: { type: String, required: true, unique: true },
    password: { type: String, required: true },
    role: { type: String, enum: ["Admin", "Seller", "Customer"], required: true }
});

const User = mongoose.model('EcommerceManagementUser', userSchema);

let dataRecords = [
    { id: 1, title: 'Sample Record 1', description: 'Ecommerce Management data 1' },
    { id: 2, title: 'Sample Record 2', description: 'Ecommerce Management data 2' }
];

function authenticate(req, res, next) {
    const authHeader = req.headers['authorization'];
    const token = authHeader && authHeader.split(' ')[1];
    if (!token) return res.status(401).json({ success: false, message: 'Access Denied: Missing Bearer Token' });
    jwt.verify(token, JWT_SECRET, (err, user) => {
        if (err) return res.status(403).json({ success: false, message: 'Invalid or Expired Token' });
        req.user = user;
        next();
    });
}

function authorizeRoles(...allowedRoles) {
    return (req, res, next) => {
        if (!req.user || !allowedRoles.includes(req.user.role)) {
            return res.status(403).json({
                success: false,
                statusCode: 403,
                error: 'Forbidden',
                message: `Access Forbidden: Role '${req.user ? req.user.role : 'Unknown'}' is not authorized to perform this operation. Required: [${allowedRoles.join(', ')}]`
            });
        }
        next();
    };
}

app.post('/api/register', async (req, res) => {
    try {
        const { name, email, password, role } = req.body;
        if (!["Admin", "Seller", "Customer"].includes(role)) {
            return res.status(400).json({ message: 'Invalid role. Choose from: ' + ["Admin", "Seller", "Customer"].join(', ') });
        }
        const newUser = new User({ name, email, password, role });
        await newUser.save();
        res.status(201).json({ success: true, message: 'User registered with role ' + role });
    } catch (e) {
        res.status(400).json({ message: e.message });
    }
});

app.post('/api/login', async (req, res) => {
    try {
        const { email, password } = req.body;
        const user = await User.findOne({ email, password });
        if (!user) return res.status(401).json({ message: 'Invalid email or password' });
        const token = jwt.sign({ id: user._id, name: user.name, role: user.role }, JWT_SECRET, { expiresIn: '2h' });
        res.status(200).json({ success: true, message: 'Login successful', role: user.role, token });
    } catch (e) {
        res.status(500).json({ message: e.message });
    }
});

app.get('/api/ecommerce/records', authenticate, authorizeRoles('Admin', 'Seller', 'Customer'), (req, res) => {
    res.status(200).json({ success: true, user: req.user, data: dataRecords });
});

app.post('/api/ecommerce/records', authenticate, authorizeRoles('Admin', 'Seller'), (req, res) => {
    const newRecord = { id: dataRecords.length + 1, ...req.body };
    dataRecords.push(newRecord);
    res.status(201).json({ success: true, message: 'Record added', data: newRecord });
});

app.put('/api/ecommerce/records/:id', authenticate, authorizeRoles('Admin', 'Seller'), (req, res) => {
    const id = parseInt(req.params.id);
    const item = dataRecords.find(d => d.id === id);
    if (!item) return res.status(404).json({ message: 'Record not found' });
    Object.assign(item, req.body);
    res.status(200).json({ success: true, message: 'Record updated', data: item });
});

app.delete('/api/ecommerce/records/:id', authenticate, authorizeRoles('Admin'), (req, res) => {
    const id = parseInt(req.params.id);
    const idx = dataRecords.findIndex(d => d.id === id);
    if (idx === -1) return res.status(404).json({ message: 'Record not found' });
    const deleted = dataRecords.splice(idx, 1);
    res.status(200).json({ success: true, message: 'Record deleted by ' + req.user.role, data: deleted[0] });
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Endpoint: http://localhost:${PORT}/api/ecommerce/records`);
});
