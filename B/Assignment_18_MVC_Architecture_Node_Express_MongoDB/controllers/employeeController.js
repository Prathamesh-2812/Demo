const Employee = require('../models/Employee');

exports.getAll = async (req, res) => {
    try {
        const items = await Employee.find();
        res.status(200).json({ success: true, count: items.length, data: items });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};

exports.getById = async (req, res) => {
    try {
        const item = await Employee.findById(req.params.id);
        if (!item) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, data: item });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};

exports.create = async (req, res) => {
    try {
        const newItem = new Employee(req.body);
        const saved = await newItem.save();
        res.status(201).json({ success: true, message: 'Employee created', data: saved });
    } catch (err) {
        res.status(400).json({ success: false, message: err.message });
    }
};

exports.update = async (req, res) => {
    try {
        const updated = await Employee.findByIdAndUpdate(req.params.id, req.body, { new: true });
        if (!updated) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, message: 'Employee updated', data: updated });
    } catch (err) {
        res.status(400).json({ success: false, message: err.message });
    }
};

exports.delete = async (req, res) => {
    try {
        const deleted = await Employee.findByIdAndDelete(req.params.id);
        if (!deleted) return res.status(404).json({ success: false, message: 'Not found' });
        res.status(200).json({ success: true, message: 'Employee deleted', data: deleted });
    } catch (err) {
        res.status(500).json({ success: false, message: err.message });
    }
};
