const express = require('express');
const app = express();
const PORT = 3000;

app.use(express.json());

// In-memory array store for Book
let items = [
    {
        "id": 1,
        "title": "Eloquent JavaScript",
        "author": "Marijn Haverbeke",
        "price": 650
    },
    {
        "id": 2,
        "title": "Node.js Design Patterns",
        "author": "Mario Casciaro",
        "price": 920
    },
    {
        "id": 3,
        "title": "Learning React",
        "author": "Alex Banks",
        "price": 580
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
        if (!isUpdate && (body.title === undefined || body.title === '')) {
        errors.push('Title is required');
    }
    if (!isUpdate && (body.author === undefined || body.author === '')) {
        errors.push('Author is required');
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
app.get('/api/books', (req, res) => {
    res.status(200).json({
        success: true,
        statusCode: 200,
        count: items.length,
        data: items
    });
});

// 2. GET BY ID: Fetch single record by ID -> Status 200 or 404 / 400
app.get('/api/books/:id', (req, res) => {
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
            message: 'Book not found with ID ' + id
        });
    }

    res.status(200).json({
        success: true,
        statusCode: 200,
        data: item
    });
});

// 3. POST: Add new record -> Status 201 or 400
app.post('/api/books', (req, res) => {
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
            message: 'Book with ID ' + id + ' already exists.'
        });
    }

    const newItem = { ...body, id };
    items.push(newItem);
    res.status(201).json({
        success: true,
        statusCode: 201,
        message: 'Book created successfully',
        data: newItem
    });
});

// 4. PUT: Complete update -> Status 200 or 404 / 400
app.put('/api/books/:id', (req, res) => {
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
            message: 'Book not found with ID ' + id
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
        message: 'Book fully updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH: Partial update -> Status 200 or 404 / 400
app.patch('/api/books/:id', (req, res) => {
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
            message: 'Book not found with ID ' + id
        });
    }

    Object.assign(item, req.body);
    item.id = id;
    res.status(200).json({
        success: true,
        statusCode: 200,
        message: 'Book partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE: Delete record -> Status 200 or 404 / 400
app.delete('/api/books/:id', (req, res) => {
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
            message: 'Book not found with ID ' + id
        });
    }

    const deleted = items.splice(index, 1);
    res.status(200).json({
        success: true,
        statusCode: 200,
        message: 'Book deleted successfully',
        data: deleted[0]
    });
});

// Server start
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Test endpoint in Postman: http://localhost:${PORT}/api/books`);
});
