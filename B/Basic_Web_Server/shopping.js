const express = require('express');
const app = express();
const PORT = 3000;

// GET Routes
app.get('/', (req, res) => {
    res.send('Welcome to Shopping');
});

app.get('/electronics', (req, res) => {
    res.send('Electronics Products');
});

app.get('/clothing', (req, res) => {
    res.send('Clothing Products');
});

app.get('/books', (req, res) => {
    res.send('Available Books');
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
});
