const express = require('express');
const app = express();
const PORT = 3000;

// GET Routes
app.get('/', (req, res) => {
    res.send('Welcome to Student Portal');
});

app.get('/students', (req, res) => {
    res.send('Student Information');
});

app.get('/faculty', (req, res) => {
    res.send('Faculty Information');
});

app.get('/department', (req, res) => {
    res.send('Department Information');
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
});
