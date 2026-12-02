const Book = require('../models/Book');

// Controller: Get All
exports.getAll = async (req, res) => {
    try {
        const items = await Book.find();
        res.status(200).json({ success: true, count: items.length, data: items });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};

// Controller: Get By ID
exports.getById = async (req, res) => {
    try {
        const item = await Book.findById(req.params.id);
        if (!item) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, data: item });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};

// Controller: Create
exports.create = async (req, res) => {
    try {
        const newItem = new Book(req.body);
        const saved = await newItem.save();
        res.status(201).json({ success: true, message: 'Book created', data: saved });
    } catch (err) {
        res.status(400).json({ success: false, message: err.message });
    }
};

// Controller: Update
exports.update = async (req, res) => {
    try {
        const updated = await Book.findByIdAndUpdate(req.params.id, req.body, { new: true });
        if (!updated) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, message: 'Book updated', data: updated });
    } catch (err) {
        res.status(400).json({ success: false, message: err.message });
    }
};

// Controller: Delete
exports.delete = async (req, res) => {
    try {
        const deleted = await Book.findByIdAndDelete(req.params.id);
        if (!deleted) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, message: 'Book deleted', data: deleted });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};
