const Product = require('../models/Product');

// Controller: Get All
exports.getAll = async (req, res) => {
    try {
        const items = await Product.find();
        res.status(200).json({ success: true, count: items.length, data: items });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};

// Controller: Get By ID
exports.getById = async (req, res) => {
    try {
        const item = await Product.findById(req.params.id);
        if (!item) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, data: item });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};

// Controller: Create
exports.create = async (req, res) => {
    try {
        const newItem = new Product(req.body);
        const saved = await newItem.save();
        res.status(201).json({ success: true, message: 'Product created', data: saved });
    } catch (err) {
        res.status(400).json({ success: false, message: err.message });
    }
};

// Controller: Update
exports.update = async (req, res) => {
    try {
        const updated = await Product.findByIdAndUpdate(req.params.id, req.body, { new: true });
        if (!updated) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, message: 'Product updated', data: updated });
    } catch (err) {
        res.status(400).json({ success: false, message: err.message });
    }
};

// Controller: Delete
exports.delete = async (req, res) => {
    try {
        const deleted = await Product.findByIdAndDelete(req.params.id);
        if (!deleted) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, message: 'Product deleted', data: deleted });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};
