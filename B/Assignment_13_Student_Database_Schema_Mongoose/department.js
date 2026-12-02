const express = require('express');
const mongoose = require('mongoose');
const app = express();
const PORT = 3000;

app.use(express.json());

const MONGO_URI = 'mongodb://127.0.0.1:27017/collegeDB';
mongoose.connect(MONGO_URI)
    .then(() => console.log('✅ Connected to MongoDB (collegeDB)'))
    .catch(err => console.log('⚠️ MongoDB connection warning: ' + err.message));

// Schema with Required Validation & Unique Field
const schema = new mongoose.Schema({
    departmentName: { type: String, required: [true, 'Department Name is required'] },
    departmentCode: { type: String, required: [true, 'Department Code is required'], unique: true },
    hodName: { type: String, required: [true, 'HOD Name is required'] },
    building: { type: String, required: true },
    totalSeats: { type: Number, required: true },
    establishedYear: { type: Number, required: true }
});
const Model = mongoose.model('DepartmentSchemaModel', schema, 'departments_schema');

// POST - Insert record with Mongoose Validation
app.post('/api/departments', async (req, res) => {
    try {
        const newRecord = new Model(req.body);
        const saved = await newRecord.save();
        res.status(201).json({
            success: true,
            message: 'Department record inserted successfully',
            data: saved
        });
    } catch (error) {
        // Handle Mongoose Validation Error (HTTP 400) or Duplicate Key Error (11000)
        if (error.code === 11000) {
            return res.status(400).json({
                success: false,
                statusCode: 400,
                error: 'Duplicate Key Error',
                message: 'A record with this unique field already exists.'
            });
        }
        res.status(400).json({
            success: false,
            statusCode: 400,
            error: 'Validation Error',
            message: error.message
        });
    }
});

// GET - Retrieve all records
app.get('/api/departments', async (req, res) => {
    try {
        const records = await Model.find();
        res.status(200).json({
            success: true,
            statusCode: 200,
            count: records.length,
            data: records
        });
    } catch (error) {
        res.status(500).json({ success: false, statusCode: 500, message: error.message });
    }
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Endpoint: http://localhost:${PORT}/api/departments`);
});
