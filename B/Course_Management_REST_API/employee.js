const express = require('express');
const app = express();
const PORT = 3000;

app.use(express.json());

// In-memory array store for Employee
let items = [
    {
        "id": 1,
        "name": "Sunil Joshi",
        "department": "Accounts",
        "salary": 52000
    },
    {
        "id": 2,
        "name": "Pooja Hegde",
        "department": "Development",
        "salary": 75000
    },
    {
        "id": 3,
        "name": "Amitabh Bose",
        "department": "Operations",
        "salary": 61000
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
    if (!isUpdate && (body.department === undefined || body.department === '')) {
        errors.push('Department is required');
    }
    if (!isUpdate && (body.salary === undefined || body.salary === '')) {
        errors.push('Salary is required');
    }

    return errors;
}

// -------------------------------------------------------------
// REST API ROUTES TESTABLE IN POSTMAN
// -------------------------------------------------------------

// 1. GET ALL: Fetch all records -> Status 200
app.get('/api/employees', (req, res) => {
    res.status(200).json({
        success: true,
        statusCode: 200,
        count: items.length,
        data: items
    });
});

// 2. GET BY ID: Fetch single record by ID -> Status 200 or 404 / 400
app.get('/api/employees/:id', (req, res) => {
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
            message: 'Employee not found with ID ' + id
        });
    }

    res.status(200).json({
        success: true,
        statusCode: 200,
        data: item
    });
});

// 3. POST: Add new record -> Status 201 or 400
app.post('/api/employees', (req, res) => {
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
            message: 'Employee with ID ' + id + ' already exists.'
        });
    }

    const newItem = { ...body, id };
    items.push(newItem);
    res.status(201).json({
        success: true,
        statusCode: 201,
        message: 'Employee created successfully',
        data: newItem
    });
});

// 4. PUT: Complete update -> Status 200 or 404 / 400
app.put('/api/employees/:id', (req, res) => {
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
            message: 'Employee not found with ID ' + id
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
        message: 'Employee fully updated successfully (PUT)',
        data: items[index]
    });
});

// 5. PATCH: Partial update -> Status 200 or 404 / 400
app.patch('/api/employees/:id', (req, res) => {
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
            message: 'Employee not found with ID ' + id
        });
    }

    Object.assign(item, req.body);
    item.id = id;
    res.status(200).json({
        success: true,
        statusCode: 200,
        message: 'Employee partially updated successfully (PATCH)',
        data: item
    });
});

// 6. DELETE: Delete record -> Status 200 or 404 / 400
app.delete('/api/employees/:id', (req, res) => {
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
            message: 'Employee not found with ID ' + id
        });
    }

    const deleted = items.splice(index, 1);
    res.status(200).json({
        success: true,
        statusCode: 200,
        message: 'Employee deleted successfully',
        data: deleted[0]
    });
});

// Server start
app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Test endpoint in Postman: http://localhost:${PORT}/api/employees`);
});
