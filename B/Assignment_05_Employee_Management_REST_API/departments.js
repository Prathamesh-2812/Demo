const express = require('express');
const app = express();
const PORT = 3000;

// Middleware to parse JSON request bodies
app.use(express.json());

// In-memory data store for Department
let items = [
    {
        "id": 1,
        "name": "Computer Science",
        "hod": "Dr. A. P. Verma",
        "totalEmployees": 24,
        "location": "Building A"
    },
    {
        "id": 2,
        "name": "Information Technology",
        "hod": "Dr. S. K. Rao",
        "totalEmployees": 18,
        "location": "Building B"
    },
    {
        "id": 3,
        "name": "Mechanical Engineering",
        "hod": "Dr. R. M. Kale",
        "totalEmployees": 20,
        "location": "Workshop Block"
    },
    {
        "id": 4,
        "name": "Human Resources",
        "hod": "Mrs. Kavita Singh",
        "totalEmployees": 10,
        "location": "Admin Block"
    },
    {
        "id": 5,
        "name": "Finance & Accounts",
        "hod": "Mr. Suresh Iyer",
        "totalEmployees": 8,
        "location": "Main Tower"
    }
];

// 1. GET ALL - Fetch all items
app.get('/api/departments', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID - Fetch a single item by ID
app.get('/api/departments/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'Department not found with id ' + id });
    }
    res.status(200).json(item);
});

// 3. POST - Add a new item
app.post('/api/departments', (req, res) => {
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
        message: 'Department added successfully',
        data: newItem
    });
});

// 4. PUT - Replace/Update an entire item
app.put('/api/departments/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'Department not found with id ' + id });
    }
    // Replace item while preserving ID
    items[index] = { id, ...req.body };
    res.status(200).json({
        message: 'Department updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH - Partially update an existing item
app.patch('/api/departments/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'Department not found with id ' + id });
    }
    // Merge new fields into existing item
    Object.assign(item, req.body);
    item.id = id; // Ensure ID remains immutable
    res.status(200).json({
        message: 'Department partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE - Remove an item by ID
app.delete('/api/departments/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'Department not found with id ' + id });
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'Department deleted successfully',
        data: deleted[0]
    });
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`API Endpoint: http://localhost:${PORT}/api/departments`);
});
