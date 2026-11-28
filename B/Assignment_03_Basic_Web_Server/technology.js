const express = require('express');
const app = express();
const PORT = 3000;

// GET Routes
app.get('/', (req, res) => {
    res.send('Hello World');
});

app.get('/node', (req, res) => {
    res.send('Welcome to Node.js');
});

app.get('/express', (req, res) => {
    res.send('Welcome to Express.js');
});

app.get('/mongodb', (req, res) => {
    res.send('Welcome to MongoDB');
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
});
