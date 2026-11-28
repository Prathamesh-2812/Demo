const express = require('express');
const path = require('path');
const app = express();
const PORT = 3000;

app.use(express.json());

// In-memory array store for Student Book
let items = [
    {
        "id": 1,
        "title": "Engineering Mathematics I",
        "author": "Grewal",
        "price": 450
    },
    {
        "id": 2,
        "title": "Programming in ANSI C",
        "author": "Balagurusamy",
        "price": 380
    },
    {
        "id": 3,
        "title": "Modern Digital Electronics",
        "author": "R. P. Jain",
        "price": 520
    }
];

// Schema endpoint for dynamic HTML UI
app.get('/api/schema', (req, res) => {
    res.json({
        entity: 'Student Book',
        endpoint: '/api/books',
        fields: ["id", "title", "author", "price"]
    });
});

// Serve HTML UI at GET /
app.get('/', (req, res) => {
    res.sendFile(path.join(__dirname, 'index.html'));
});

// 1. GET ALL -> Status 200
app.get('/api/books', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID -> Status 200 or 404
app.get('/api/books/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ error: 'Not Found', message: 'Student Book not found with ID ' + id });
    }
    res.status(200).json(item);
});

// 3. POST -> Status 201
app.post('/api/books', (req, res) => {
    const newItem = req.body;
    if (!newItem.id) {
        const maxId = items.length > 0 ? Math.max(...items.map(i => i.id)) : 0;
        newItem.id = maxId + 1;
    } else {
        newItem.id = parseInt(newItem.id);
    }
    items.push(newItem);
    res.status(201).json({
        message: 'Student Book created successfully',
        data: newItem
    });
});

// 4. PUT -> Status 200 or 404
app.put('/api/books/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ error: 'Not Found', message: 'Student Book not found with ID ' + id });
    }
    items[index] = { ...req.body, id };
    res.status(200).json({
        message: 'Student Book updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH -> Status 200 or 404
app.patch('/api/books/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ error: 'Not Found', message: 'Student Book not found with ID ' + id });
    }
    Object.assign(item, req.body);
    item.id = id;
    res.status(200).json({
        message: 'Student Book partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE -> Status 200 or 404
app.delete('/api/books/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ error: 'Not Found', message: 'Student Book not found with ID ' + id });
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'Student Book deleted successfully',
        data: deleted[0]
    });
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Web Interface (HTML): http://localhost:${PORT}/`);
    console.log(`REST API Endpoint:    http://localhost:${PORT}/api/books`);
});
