const express = require('express');
const mongoose = require('mongoose');
const app = express();
const PORT = 3000;

app.use(express.json());

const MONGO_URI = 'mongodb://127.0.0.1:27017/customerDB';
mongoose.connect(MONGO_URI)
    .then(() => console.log('✅ Connected to MongoDB (customerDB)'))
    .catch(err => console.log('⚠️ MongoDB connection warning: ' + err.message));

// User Schema with email validation
const userSchema = new mongoose.Schema({
    name: { type: String, required: [true, 'Name is required'] },
    email: {
        type: String,
        required: [true, 'Email is required'],
        unique: true,
        match: [/^\S+@\S+\.\S+$/, 'Please enter a valid email address']
    },
    password: {
        type: String,
        required: [true, 'Password is required'],
        minlength: [6, 'Password must be at least 6 characters']
    }
});

const User = mongoose.model('Customer', userSchema, 'customers_auth');

// 1. POST /api/register
app.post('/api/register', async (req, res) => {
    try {
        const { name, email, password } = req.body;
        if (!name || !email || !password) {
            return res.status(400).json({ success: false, message: 'All fields (name, email, password) are required' });
        }

        // Check if email already exists
        const existing = await User.findOne({ email });
        if (existing) {
            return res.status(400).json({ success: false, message: 'Email already exists. Please login.' });
        }

        const newUser = new User({ name, email, password });
        await newUser.save();
        res.status(201).json({
            success: true,
            message: 'Customer registered successfully',
            data: { id: newUser._id, name: newUser.name, email: newUser.email }
        });
    } catch (error) {
        res.status(400).json({ success: false, message: error.message });
    }
});

// 2. POST /api/login
app.post('/api/login', async (req, res) => {
    try {
        const { email, password } = req.body;
        if (!email || !password) {
            return res.status(400).json({ success: false, message: 'Email and password are required' });
        }

        // Verify email
        const user = await User.findOne({ email });
        if (!user) {
            return res.status(404).json({ success: false, message: 'User not found. Please register first.' });
        }

        // Verify password
        if (user.password !== password) {
            return res.status(401).json({ success: false, message: 'Invalid password credentials' });
        }

        res.status(200).json({
            success: true,
            message: 'Customer login successful',
            user: { id: user._id, name: user.name, email: user.email }
        });
    } catch (error) {
        res.status(500).json({ success: false, message: error.message });
    }
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Endpoints: POST /api/register | POST /api/login`);
});
