const express = require('express');
const app = express();
const PORT = 3000;

// GET Routes
app.get('/', (req, res) => {
    res.send('Welcome to College');
});

app.get('/about', (req, res) => {
    res.send('About College');
});

app.get('/courses', (req, res) => {
    res.send('Available Courses');
});

app.get('/contact', (req, res) => {
    res.send('Contact Information');
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
});
