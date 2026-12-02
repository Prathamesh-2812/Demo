const mongoose = require('mongoose');

const StudentSchema = new mongoose.Schema({ name: String, rollNo: Number, course: String, marks: Number });

module.exports = mongoose.model('Student', StudentSchema);
