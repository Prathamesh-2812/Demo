const express = require('express');
const path = require('path');
const app = express();
const PORT = 3000;

app.use(express.json());

// In-memory array store for Faculty
let items = [
    {
        "id": 1,
        "name": "Dr. Ajay Bhalerao",
        "department": "AI & DS",
        "designation": "Professor"
    },
    {
        "id": 2,
        "name": "Prof. Rashmi Naik",
        "department": "Information Tech",
        "designation": "Assistant Professor"
    },
    {
        "id": 3,
        "name": "Dr. Vikas Thorat",
        "department": "Robotics",
        "designation": "HOD"
    }
];

// Schema endpoint for dynamic HTML UI
app.get('/api/schema', (req, res) => {
    res.json({
        entity: 'Faculty',
        endpoint: '/api/faculty',
        fields: ["id", "name", "department", "designation"]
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
    ["id", "name", "department", "designation"].forEach(f => {
        if (f !== 'id' && !isUpdate && (body[f] === undefined || body[f] === '')) {
            errors.push(f + ' is required.');
        }
    });
    return errors;
}

// 1. GET ALL -> Status 200
app.get('/api/faculty', (req, res) => {
    res.status(200).json(items);
});

// 2. GET BY ID -> Status 200 or 404 / 400
app.get('/api/faculty/:id', (req, res, next) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        const err = new Error('Invalid ID format. ID must be an integer.');
        err.status = 400;
        return next(err);
    }
    const item = items.find(i => i.id === id);
    if (!item) {
        const err = new Error('Faculty not found with ID ' + id);
        err.status = 404;
        return next(err);
    }
    res.status(200).json(item);
});

// 3. POST -> Status 201 or 400
app.post('/api/faculty', (req, res, next) => {
    const body = req.body;
    const errors = validate(body, false);
    if (errors.length > 0) {
        const err = new Error(errors.join(', '));
        err.status = 400;
        return next(err);
    }
    const id = parseInt(body.id);
    if (items.some(i => i.id === id)) {
        const err = new Error('Faculty with ID ' + id + ' already exists.');
        err.status = 400;
        return next(err);
    }
    const newItem = { ...body, id };
    items.push(newItem);
    res.status(201).json({
        message: 'Faculty created successfully',
        data: newItem
    });
});

// 4. PUT -> Status 200 or 404 / 400
app.put('/api/faculty/:id', (req, res, next) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        const err = new Error('Invalid ID format.');
        err.status = 400;
        return next(err);
    }
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        const err = new Error('Faculty not found with ID ' + id);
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
        message: 'Faculty updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH -> Status 200 or 404 / 400
app.patch('/api/faculty/:id', (req, res, next) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        const err = new Error('Invalid ID format.');
        err.status = 400;
        return next(err);
    }
    const item = items.find(i => i.id === id);
    if (!item) {
        const err = new Error('Faculty not found with ID ' + id);
        err.status = 404;
        return next(err);
    }
    Object.assign(item, req.body);
    item.id = id;
    res.status(200).json({
        message: 'Faculty partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE -> Status 200 or 404 / 400
app.delete('/api/faculty/:id', (req, res, next) => {
    const id = parseInt(req.params.id);
    if (isNaN(id)) {
        const err = new Error('Invalid ID format.');
        err.status = 400;
        return next(err);
    }
    const index = items.findIndex(i => i.id === id);
    if (index === -1) {
        const err = new Error('Faculty not found with ID ' + id);
        err.status = 404;
        return next(err);
    }
    const deleted = items.splice(index, 1);
    res.status(200).json({
        message: 'Faculty deleted successfully',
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
    console.log(`REST API Endpoint:    http://localhost:${PORT}/api/faculty`);
});
