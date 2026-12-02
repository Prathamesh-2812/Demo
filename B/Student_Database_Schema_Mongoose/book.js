const express = require('express');
const mongoose = require('mongoose');
const app = express();
const PORT = 3000;

app.use(express.json());

const MONGO_URI = 'mongodb://127.0.0.1:27017/libraryDB';
mongoose.connect(MONGO_URI)
    .then(() => console.log('✅ Connected to MongoDB (libraryDB)'))
    .catch(err => console.log('⚠️ MongoDB connection warning: ' + err.message));

// Schema with Required Validation & Unique Field
const schema = new mongoose.Schema({
    title: { type: String, required: [true, 'Book Title is required'] },
    isbn: { type: String, required: [true, 'ISBN is required'], unique: true },
    author: { type: String, required: [true, 'Author is required'] },
    publisher: { type: String, required: true },
    category: { type: String, required: true },
    price: { type: Number, required: true }
});
const Model = mongoose.model('BookSchemaModel', schema, 'books_schema');

// POST - Insert record with Mongoose Validation
app.post('/api/books', async (req, res) => {
    try {
        const newRecord = new Model(req.body);
        const saved = await newRecord.save();
        res.status(201).json({
            success: true,
            message: 'Book record inserted successfully',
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
app.get('/api/books', async (req, res) => {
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
    console.log(`Endpoint: http://localhost:${PORT}/api/books`);
});
