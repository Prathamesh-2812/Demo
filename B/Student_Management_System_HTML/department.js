const express = require('express');
const path = require('path');
const app = express();
const PORT = 3000;

app.use(express.json());

// In-memory array store for Department
let items = [
    {
        "id": 1,
        "name": "Computer Engineering",
        "hod": "Dr. Sharma",
        "totalFaculty": 18
    },
    {
        "id": 2,
        "name": "Civil Engineering",
        "hod": "Dr. Joshi",
        "totalFaculty": 12
    },
    {
        "id": 3,
        "name": "Information Technology",
        "hod": "Dr. Patil",
        "totalFaculty": 15
    }
];

// Schema endpoint for dynamic HTML UI
app.get('/api/schema', (req, res) => {
    res.json({
        entity: 'Department',
        endpoint: '/api/departments',
        fields: ["id", "name", "hod", "totalFaculty"]
    });
});

// Serve HTML UI at GET /
app.get('/', (req, res) => {
    res.sendFile(path.join(__dirname, 'index.html'));
});

// 1. GET ALL -> Status 200
app.get('/api/departments', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID -> Status 200 or 404
app.get('/api/departments/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ error: 'Not Found', message: 'Department not found with ID ' + id });
    }
    res.status(200).json(item);
});

// 3. POST -> Status 201
app.post('/api/departments', (req, res) => {
    const newItem = req.body;
    if (!newItem.id) {
        const maxId = items.length > 0 ? Math.max(...items.map(i => i.id)) : 0;
        newItem.id = maxId + 1;
    } else {
        newItem.id = parseInt(newItem.id);
    }
    items.push(newItem);
    res.status(201).json({
        message: 'Department created successfully',
        data: newItem
    });
});

// 4. PUT -> Status 200 or 404
app.put('/api/departments/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ error: 'Not Found', message: 'Department not found with ID ' + id });
    }
    items[index] = { ...req.body, id };
    res.status(200).json({
        message: 'Department updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH -> Status 200 or 404
app.patch('/api/departments/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ error: 'Not Found', message: 'Department not found with ID ' + id });
    }
    Object.assign(item, req.body);
    item.id = id;
    res.status(200).json({
        message: 'Department partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE -> Status 200 or 404
app.delete('/api/departments/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ error: 'Not Found', message: 'Department not found with ID ' + id });
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'Department deleted successfully',
        data: deleted[0]
    });
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Web Interface (HTML): http://localhost:${PORT}/`);
    console.log(`REST API Endpoint:    http://localhost:${PORT}/api/departments`);
});
