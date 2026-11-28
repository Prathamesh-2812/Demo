const express = require('express');
const app = express();
const PORT = 3000;

app.use(express.json());

// In-memory array store for Product
let items = [
    {
        "id": 1,
        "name": "Gaming Mouse",
        "category": "Accessories",
        "price": 1499
    },
    {
        "id": 2,
        "name": "Mechanical Keyboard",
        "category": "Hardware",
        "price": 3299
    },
    {
        "id": 3,
        "name": "24-inch Monitor",
        "category": "Electronics",
        "price": 11500
    }
];

// Validation Helper
function validatePayload(body, isUpdate = false) {
    const errors = [];
    if (!isUpdate) {
        if (body.id === undefined || isNaN(Number(body.id))) {
            errors.push('Valid ID is required');
        }
    }
        if (!isUpdate && (body.name === undefined || body.name === '')) {
        errors.push('Name is required');
    }
    if (!isUpdate && (body.category === undefined || body.category === '')) {
        errors.push('Category is required');
    }
    if (!isUpdate && (body.price === undefined || body.price === '')) {
        errors.push('Price is required');
    }

    return errors;
}

// -------------------------------------------------------------
// REST API ROUTES TESTABLE IN POSTMAN
// -------------------------------------------------------------

// 1. GET ALL: Fetch all records -> Status 200
app.get('/api/products', (req, res) => {
    res.status(200).json({
        success: true,
        statusCode: 200,
        count: items.length,
        data: items
    });
});

// 2. GET BY ID: Fetch single record by ID -> Status 200 or 404 / 400
app.get('/api/products/:id', (req, res) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        return res.status(400).json({
            success: false,
            statusCode: 400,
            message: 'Invalid request: ID must be a numeric integer.'
        });
    }

    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({
            success: false,
            statusCode: 404,
            message: 'Product not found with ID ' + id
        });
    }

    res.status(200).json({
        success: true,
        statusCode: 200,
        data: item
    });
});

// 3. POST: Add new record -> Status 201 or 400
app.post('/api/products', (req, res) => {
    const body = req.body;
    const errors = validatePayload(body, false);

    if (errors.length > 0) {
        return res.status(400).json({
            success: false,
            statusCode: 400,
            message: 'Validation failed: ' + errors.join(', ')
        });
    }

    const id = parseInt(body.id);
    const exists = items.some(i => i.id === id);
    if (exists) {
        return res.status(400).json({
            success: false,
            statusCode: 400,
            message: 'Product with ID ' + id + ' already exists.'
        });
    }

    const newItem = { ...body, id };
    items.push(newItem);
    res.status(201).json({
        success: true,
        statusCode: 201,
        message: 'Product created successfully',
        data: newItem
    });
});

// 4. PUT: Complete update -> Status 200 or 404 / 400
app.put('/api/products/:id', (req, res) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        return res.status(400).json({
            success: false,
            statusCode: 400,
            message: 'Invalid request: ID must be a numeric integer.'
        });
    }

    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({
            success: false,
            statusCode: 404,
            message: 'Product not found with ID ' + id
        });
    }

    const errors = validatePayload(req.body, true);
    if (errors.length > 0) {
        return res.status(400).json({
            success: false,
            statusCode: 400,
            message: 'Validation failed: ' + errors.join(', ')
        });
    }

    items[index] = { ...req.body, id };
    res.status(200).json({
        success: true,
        statusCode: 200,
        message: 'Product fully updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH: Partial update -> Status 200 or 404 / 400
app.patch('/api/products/:id', (req, res) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        return res.status(400).json({
            success: false,
            statusCode: 400,
            message: 'Invalid request: ID must be a numeric integer.'
        });
    }

    const item = items.find(i => i.id === id);
    if (!item) {
        return res.status(404).json({
            success: false,
            statusCode: 404,
            message: 'Product not found with ID ' + id
        });
    }

    Object.assign(item, req.body);
    item.id = id;
    res.status(200).json({
        success: true,
        statusCode: 200,
        message: 'Product partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE: Delete record -> Status 200 or 404 / 400
app.delete('/api/products/:id', (req, res) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        return res.status(400).json({
            success: false,
            statusCode: 400,
            message: 'Invalid request: ID must be a numeric integer.'
        });
    }

    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        return res.status(404).json({
            success: false,
            statusCode: 404,
            message: 'Product not found with ID ' + id
        });
    }

    const deleted = items.splice(index, 1);
    res.status(200).json({
        success: true,
        statusCode: 200,
        message: 'Product deleted successfully',
        data: deleted[0]
    });
});

// Server start
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Test endpoint in Postman: http://localhost:${PORT}/api/products`);
});
