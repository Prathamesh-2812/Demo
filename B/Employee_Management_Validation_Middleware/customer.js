const express = require('express');
const path = require('path');
const app = express();
const PORT = 3000;

app.use(express.json());

// In-memory array store for Customer
let items = [
    {
        "id": 1,
        "name": "Manish Gupta",
        "email": "manish@example.com",
        "mobile": "9811223344"
    },
    {
        "id": 2,
        "name": "Pallavi Joshi",
        "email": "pallavi@example.com",
        "mobile": "9822334455"
    },
    {
        "id": 3,
        "name": "Kiran Salunke",
        "email": "kiran@example.com",
        "mobile": "9833445566"
    }
];

// Schema endpoint for dynamic HTML UI
app.get('/api/schema', (req, res) => {
    res.json({
        entity: 'Customer',
        endpoint: '/api/customers',
        fields: ["id", "name", "email", "mobile"]
    });
});

// Serve HTML UI at GET /
app.get('/', (req, res) => {
    res.sendFile(path.join(__dirname, 'index.html'));
});

// Validation helper
function validate(body, isUpdate = false) {
    const errors = [];
    if (!isUpdate) {
        if (body.id === undefined || isNaN(Number(body.id))) {
            errors.push('Valid numeric ID is required.');
        }
    }
    ["id", "name", "email", "mobile"].forEach(f => {
        if (f !== 'id' && !isUpdate && (body[f] === undefined || body[f] === '')) {
            errors.push(f + ' is required.');
        }
    });
    return errors;
}

// 1. GET ALL -> Status 200
app.get('/api/customers', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID -> Status 200 or 404 / 400
app.get('/api/customers/:id', (req, res, next) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        const err = new Error('Invalid ID format. ID must be an integer.');
        err.status = 400;
        return next(err);
    }
    const item = items.find(i => i.id === id);
    if (!item) {
        const err = new Error('Customer not found with ID ' + id);
        err.status = 404;
        return next(err);
    }
    res.status(200).json(item);
});

// 3. POST -> Status 201 or 400
app.post('/api/customers', (req, res, next) => {
    const body = req.body;
    const errors = validate(body, false);
    if (errors.length > 0) {
        const err = new Error(errors.join(', '));
        err.status = 400;
        return next(err);
    }
    const id = parseInt(body.id);
    if (items.some(i => i.id === id)) {
        const err = new Error('Customer with ID ' + id + ' already exists.');
        err.status = 400;
        return next(err);
    }
    const newItem = { ...body, id };
    items.push(newItem);
    res.status(201).json({
        message: 'Customer created successfully',
        data: newItem
    });
});

// 4. PUT -> Status 200 or 404 / 400
app.put('/api/customers/:id', (req, res, next) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        const err = new Error('Invalid ID format.');
        err.status = 400;
        return next(err);
    }
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        const err = new Error('Customer not found with ID ' + id);
        err.status = 404;
        return next(err);
    }
    const errors = validate(req.body, true);
    if (errors.length > 0) {
        const err = new Error(errors.join(', '));
        err.status = 400;
        return next(err);
    }
    items[index] = { ...req.body, id };
    res.status(200).json({
        message: 'Customer updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH -> Status 200 or 404 / 400
app.patch('/api/customers/:id', (req, res, next) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        const err = new Error('Invalid ID format.');
        err.status = 400;
        return next(err);
    }
    const item = items.find(i => i.id === id);
    if (!item) {
        const err = new Error('Customer not found with ID ' + id);
        err.status = 404;
        return next(err);
    }
    Object.assign(item, req.body);
    item.id = id;
    res.status(200).json({
        message: 'Customer partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE -> Status 200 or 404 / 400
app.delete('/api/customers/:id', (req, res, next) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        const err = new Error('Invalid ID format.');
        err.status = 400;
        return next(err);
    }
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        const err = new Error('Customer not found with ID ' + id);
        err.status = 404;
        return next(err);
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'Customer deleted successfully',
        data: deleted[0]
    });
});

// Error Handling Middleware
app.use((err, req, res, next) => {
    const statusCode = err.status || 500;
    res.status(statusCode).json({
        success: false,
        status: statusCode,
        message: err.message || 'Internal Server Error'
    });
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Web Interface (HTML): http://localhost:${PORT}/`);
    console.log(`REST API Endpoint:    http://localhost:${PORT}/api/customers`);
});
