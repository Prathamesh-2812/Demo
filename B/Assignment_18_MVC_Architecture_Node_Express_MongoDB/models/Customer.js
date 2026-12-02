const mongoose = require('mongoose');

const CustomerSchema = new mongoose.Schema({ name: String, email: String, mobile: String, city: String });

module.exports = mongoose.model('Customer', CustomerSchema);
