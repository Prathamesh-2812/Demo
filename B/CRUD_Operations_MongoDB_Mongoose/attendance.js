const express = require('express');
const mongoose = require('mongoose');
const app = express();
const PORT = 3000;

app.use(express.json());

// MongoDB Connection
const MONGO_URI = 'mongodb://127.0.0.1:27017/collegeDB';
mongoose.connect(MONGO_URI)
    .then(() => console.log('✅ Connected to MongoDB (collegeDB)'))
    .catch(err => console.log('⚠️ MongoDB connection warning (ensure MongoDB is running): ' + err.message));

// Mongoose Schema & Model
const itemSchema = new mongoose.Schema({
    id: { type: Number, required: true, unique: true },
    studentId: { type: Number, required: true },
    studentName: { type: String, required: true },
    course: { type: String, required: true },
    date: { type: String, required: true },
    status: { type: String, enum: ['Present', 'Absent'], required: true }
});
const Model = mongoose.model('Attendance', itemSchema, 'attendance');

// 1. POST - Add record
app.post('/api/attendance', async (req, res) => {
    try {
        const newItem = new Model(req.body);
        const saved = await newItem.save();
        res.status(201).json({
            success: true,
            message: 'Attendance recorded successfully',
            data: saved
        });
    } catch (error) {
        res.status(400).json({ success: false, message: error.message });
    }
});

// 2. GET ALL - Fetch all records
app.get('/api/attendance', async (req, res) => {
    try {
        const items = await Model.find();
        res.status(200).json({ success: true, count: items.length, data: items });
    } catch (error) {
        res.status(500).json({ success: false, message: error.message });
    }
});

// 3. GET BY ID - Fetch single record
app.get('/api/attendance/:id', async (req, res) => {
    try {
        const item = await Model.findOne({ id: Number(req.params.id) });
        if (!item) return res.status(404).json({ success: false, message: 'Attendance record not found with ID ' + req.params.id });
        res.status(200).json({ success: true, data: item });
    } catch (error) {
        res.status(500).json({ success: false, message: error.message });
    }
});

// 4. PUT - Update record
app.put('/api/attendance/:id', async (req, res) => {
    try {
        const updated = await Model.findOneAndUpdate({ id: Number(req.params.id) }, req.body, { new: true, runValidators: true });
        if (!updated) return res.status(404).json({ success: false, message: 'Attendance record not found with ID ' + req.params.id });
        res.status(200).json({ success: true, message: 'Attendance updated successfully', data: updated });
    } catch (error) {
        res.status(400).json({ success: false, message: error.message });
    }
});

// 5. DELETE - Delete record
app.delete('/api/attendance/:id', async (req, res) => {
    try {
        const deleted = await Model.findOneAndDelete({ id: Number(req.params.id) });
        if (!deleted) return res.status(404).json({ success: false, message: 'Attendance record not found with ID ' + req.params.id });
        res.status(200).json({ success: true, message: 'Attendance deleted successfully', data: deleted });
    } catch (error) {
        res.status(500).json({ success: false, message: error.message });
    }
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Database: ${MONGO_URI} | Collection: attendance`);
    console.log(`Postman Endpoint: http://localhost:${PORT}/api/attendance`);
});
