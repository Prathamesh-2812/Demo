const mongoose = require('mongoose');

const FacultySchema = new mongoose.Schema({ name: String, department: String, designation: String, salary: Number });

module.exports = mongoose.model('Faculty', FacultySchema);
