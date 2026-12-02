const express = require('express');
const app = express();
const PORT = 3000;

// Middleware to parse JSON request bodies
app.use(express.json());

// In-memory data store for Faculty
let items = [
    {
        "id": 1,
        "name": "Dr. Ramesh Sharma",
        "department": "Computer Engineering",
        "designation": "Professor",
        "salary": 95000
    },
    {
        "id": 2,
        "name": "Prof. Sunita Patil",
        "department": "Information Technology",
        "designation": "Associate Professor",
        "salary": 78000
    },
    {
        "id": 3,
        "name": "Dr. Amit Deshmukh",
        "department": "Mechanical Engineering",
        "designation": "HOD",
        "salary": 110000
    },
    {
        "id": 4,
        "name": "Prof. Sneha Kulkarni",
        "department": "Electronics",
        "designation": "Assistant Professor",
        "salary": 62000
    },
    {
        "id": 5,
        "name": "Prof. Rahul Joshi",
        "department": "Civil Engineering",
        "designation": "Assistant Professor",
        "salary": 60000
    }
];

// 1. GET ALL - Fetch all items
app.get('/api/faculty', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID - Fetch a single item by ID
app.get('/api/faculty/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'Faculty not found with id ' + id });
    }
    res.status(200).json(item);
});

// 3. POST - Add a new item
app.post('/api/faculty', (req, res) => {
    const newItem = req.body;
    if (!newItem) {
        return res.status(400).json({ message: 'Invalid data' });
    }
    // Generate auto ID if not provided
    if (!newItem.id) {
        const maxId = items.length > 0 ? Math.max(...items.map(i => i.id)) : 0;
        newItem.id = maxId + 1;
    } else {
        newItem.id = parseInt(newItem.id);
    }
    items.push(newItem);
    res.status(201).json({
        message: 'Faculty added successfully',
        data: newItem
    });
});

// 4. PUT - Replace/Update an entire item
app.put('/api/faculty/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'Faculty not found with id ' + id });
    }
    // Replace item while preserving ID
    items[index] = { id, ...req.body };
    res.status(200).json({
        message: 'Faculty updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH - Partially update an existing item
app.patch('/api/faculty/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'Faculty not found with id ' + id });
    }
    // Merge new fields into existing item
    Object.assign(item, req.body);
    item.id = id; // Ensure ID remains immutable
    res.status(200).json({
        message: 'Faculty partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE - Remove an item by ID
app.delete('/api/faculty/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'Faculty not found with id ' + id });
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'Faculty deleted successfully',
        data: deleted[0]
    });
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`API Endpoint: http://localhost:${PORT}/api/faculty`);
});
