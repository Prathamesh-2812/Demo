const express = require('express');
const app = express();
const PORT = 3000;

// Middleware to parse JSON request bodies
app.use(express.json());

// In-memory data store for Mobile
let items = [
    {
        "id": 1,
        "name": "iPhone 15",
        "brand": "Apple",
        "price": 79999,
        "ram": "6GB",
        "storage": "128GB"
    },
    {
        "id": 2,
        "name": "Galaxy S24",
        "brand": "Samsung",
        "price": 74999,
        "ram": "8GB",
        "storage": "256GB"
    },
    {
        "id": 3,
        "name": "Pixel 8",
        "brand": "Google",
        "price": 65999,
        "ram": "8GB",
        "storage": "128GB"
    }
];

// 1. GET ALL - Fetch all items
app.get('/api/mobiles', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID - Fetch a single item by ID
app.get('/api/mobiles/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'Mobile not found with id ' + id });
    }
    res.status(200).json(item);
});

// 3. POST - Add a new item
app.post('/api/mobiles', (req, res) => {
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
        message: 'Mobile added successfully',
        data: newItem
    });
});

// 4. PUT - Replace/Update an entire item
app.put('/api/mobiles/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'Mobile not found with id ' + id });
    }
    // Replace item while preserving ID
    items[index] = { id, ...req.body };
    res.status(200).json({
        message: 'Mobile updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH - Partially update an existing item
app.patch('/api/mobiles/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'Mobile not found with id ' + id });
    }
    // Merge new fields into existing item
    Object.assign(item, req.body);
    item.id = id; // Ensure ID remains immutable
    res.status(200).json({
        message: 'Mobile partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE - Remove an item by ID
app.delete('/api/mobiles/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'Mobile not found with id ' + id });
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'Mobile deleted successfully',
        data: deleted[0]
    });
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`API Endpoint: http://localhost:${PORT}/api/mobiles`);
});
