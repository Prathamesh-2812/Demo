const express = require('express');
const mongoose = require('mongoose');
let bcrypt;
try { bcrypt = require('bcryptjs'); } catch(e) { bcrypt = require('bcrypt'); }

const app = express();
const PORT = 3000;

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

const User = mongoose.model('CustomerBcrypt', userSchema, 'customer_bcrypt');

// 1. POST /api/register - Encrypts password using bcrypt before saving
app.post('/api/register', async (req, res) => {
    try {
        const { name, email, password } = req.body;
        if (!name || !email || !password) {
            return res.status(400).json({ message: 'All fields required' });
        }

        const existing = await User.findOne({ email });
        if (existing) return res.status(400).json({ message: 'Email already registered' });

        // Salt and Hash Password
        const salt = await bcrypt.genSalt(10);
        const hashedPassword = await bcrypt.hash(password, salt);

        const newUser = new User({
            name,
            email,
            password: hashedPassword
        });
        await newUser.save();

        res.status(201).json({
            success: true,
            message: 'Customer registered successfully with encrypted password',
            storedHashPreview: hashedPassword.substring(0, 20) + '...'
        });
    } catch (e) {
        res.status(500).json({ message: e.message });
    }
});

// 2. POST /api/login - Compares plain password with hashed password using bcrypt.compare()
app.post('/api/login', async (req, res) => {
    try {
        const { email, password } = req.body;
        const user = await User.findOne({ email });
        if (!user) {
            return res.status(404).json({ success: false, message: 'User not found' });
        }

        // Compare password with bcrypt
        const isMatch = await bcrypt.compare(password, user.password);
        if (!isMatch) {
            return res.status(401).json({
                success: false,
                statusCode: 401,
                message: 'Invalid password credentials (bcrypt.compare failed)'
            });
        }

        res.status(200).json({
            success: true,
            statusCode: 200,
            message: 'Customer login successful (password matched securely)',
            user: { id: user._id, name: user.name, email: user.email }
        });
    } catch (e) {
        res.status(500).json({ message: e.message });
    }
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Endpoints: POST /api/register | POST /api/login`);
});
