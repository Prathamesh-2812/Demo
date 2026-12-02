const express = require('express');
const app = express();
const PORT = 3000;

// Middleware to parse JSON request bodies
app.use(express.json());

// In-memory data store for College Staff
let items = [
    {
        "id": 1,
        "name": "Vinod Sawant",
        "role": "Registrar",
        "department": "Administration",
        "experience": "12 years"
    },
    {
        "id": 2,
        "name": "Alka Jagtap",
        "role": "Chief Librarian",
        "department": "Library",
        "experience": "9 years"
    },
    {
        "id": 3,
        "name": "Santosh Gaikwad",
        "role": "Lab Assistant",
        "department": "Physics Lab",
        "experience": "6 years"
    },
    {
        "id": 4,
        "name": "Nitin Kamble",
        "role": "Accountant",
        "department": "Accounts Office",
        "experience": "8 years"
    },
    {
        "id": 5,
        "name": "Sunil Shinde",
        "role": "System Administrator",
        "department": "IT Cell",
        "experience": "5 years"
    }
];

// 1. GET ALL - Fetch all items
app.get('/api/collegeStaff', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID - Fetch a single item by ID
app.get('/api/collegeStaff/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'College Staff not found with id ' + id });
    }
    res.status(200).json(item);
});

// 3. POST - Add a new item
app.post('/api/collegeStaff', (req, res) => {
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
        message: 'College Staff added successfully',
        data: newItem
    });
});

// 4. PUT - Replace/Update an entire item
app.put('/api/collegeStaff/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'College Staff not found with id ' + id });
    }
    // Replace item while preserving ID
    items[index] = { id, ...req.body };
    res.status(200).json({
        message: 'College Staff updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH - Partially update an existing item
app.patch('/api/collegeStaff/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'College Staff not found with id ' + id });
    }
    // Merge new fields into existing item
    Object.assign(item, req.body);
    item.id = id; // Ensure ID remains immutable
    res.status(200).json({
        message: 'College Staff partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE - Remove an item by ID
app.delete('/api/collegeStaff/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'College Staff not found with id ' + id });
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'College Staff deleted successfully',
        data: deleted[0]
    });
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`API Endpoint: http://localhost:${PORT}/api/collegeStaff`);
});
