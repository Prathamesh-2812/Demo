const mongoose = require('mongoose');

const BookSchema = new mongoose.Schema({ title: String, author: String, price: Number, isbn: String });

module.exports = mongoose.model('Book', BookSchema);
