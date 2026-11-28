const mongoose = require('mongoose');

const CourseSchema = new mongoose.Schema({ name: String, duration: String, fees: Number, instructor: String });

module.exports = mongoose.model('Course', CourseSchema);
