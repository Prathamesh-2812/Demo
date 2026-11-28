const express = require('express');
const app = express();
const PORT = 3000;

// GET Routes
app.get('/', (req, res) => {
    res.send('Welcome to Company');
});

app.get('/services', (req, res) => {
    res.send('Company Services');
});

app.get('/team', (req, res) => {
    res.send('Team Information');
});

app.get('/contact', (req, res) => {
    res.send('Contact Details');
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
});
