const express = require('express');
const mongoose = require('mongoose');
const app = express();
const PORT = 3000;

app.use(express.json());

mongoose.connect('mongodb://127.0.0.1:27017/collegeDB')
    .then(() => console.log('✅ Connected to MongoDB for Student (MVC)'))
    .catch(err => console.log('⚠️ MongoDB warning: ' + err.message));

// Bind MVC Route
const routes = require('./routes/studentRoutes');
app.use('/api/students', routes);

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT} (MVC Architecture)`);
    console.log(`Endpoint: http://localhost:${PORT}/api/students`);
});
