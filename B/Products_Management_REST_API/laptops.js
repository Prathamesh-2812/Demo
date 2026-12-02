const express = require('express');
const app = express();
const PORT = 3000;

// Middleware to parse JSON request bodies
app.use(express.json());

// In-memory data store for Laptop
let items = [
    {
        "id": 1,
        "brand": "Dell",
        "model": "XPS 15",
        "price": 120000,
        "processor": "Intel i7",
        "ram": "16GB"
    },
    {
        "id": 2,
        "brand": "Apple",
        "model": "MacBook Air M2",
        "price": 99900,
        "processor": "M2",
        "ram": "8GB"
    },
    {
        "id": 3,
        "brand": "HP",
        "model": "Pavilion 14",
        "price": 62000,
        "processor": "AMD Ryzen 5",
        "ram": "16GB"
    }
];

// 1. GET ALL - Fetch all items
app.get('/api/laptops', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID - Fetch a single item by ID
app.get('/api/laptops/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'Laptop not found with id ' + id });
    }
    res.status(200).json(item);
});

// 3. POST - Add a new item
app.post('/api/laptops', (req, res) => {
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
        message: 'Laptop added successfully',
        data: newItem
    });
});

// 4. PUT - Replace/Update an entire item
app.put('/api/laptops/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'Laptop not found with id ' + id });
    }
    // Replace item while preserving ID
    items[index] = { id, ...req.body };
    res.status(200).json({
        message: 'Laptop updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH - Partially update an existing item
app.patch('/api/laptops/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({ message: 'Laptop not found with id ' + id });
    }
    // Merge new fields into existing item
    Object.assign(item, req.body);
    item.id = id; // Ensure ID remains immutable
    res.status(200).json({
        message: 'Laptop partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE - Remove an item by ID
app.delete('/api/laptops/:id', (req, res) => {
    const id = parseInt(req.params.id);
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({ message: 'Laptop not found with id ' + id });
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'Laptop deleted successfully',
        data: deleted[0]
    });
});

// Start Server
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`API Endpoint: http://localhost:${PORT}/api/laptops`);
});
