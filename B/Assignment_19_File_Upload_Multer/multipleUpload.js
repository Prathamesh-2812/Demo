const express = require('express');
const multer = require('multer');
const path = require('path');
const fs = require('fs');

const app = express();
const PORT = 3000;

// Ensure upload directory exists
const uploadDir = path.join(__dirname, 'uploads');
if (!fs.existsSync(uploadDir)) {
    fs.mkdirSync(uploadDir, { recursive: true });
}

// Multer Storage Configuration
const storage = multer.diskStorage({
    destination: (req, file, cb) => {
        cb(null, uploadDir);
    },
    filename: (req, file, cb) => {
        const uniqueSuffix = Date.now() + '-' + Math.round(Math.random() * 1E9);
        cb(null, file.fieldname + '-' + uniqueSuffix + path.extname(file.originalname));
    }
});

// File Filter for Allowed Extensions
const fileFilter = (req, file, cb) => {
    const ext = path.extname(file.originalname).toLowerCase().replace('.', '');
    const allowed = ["jpg", "jpeg", "png"];
    if (allowed.includes(ext)) {
        cb(null, true);
    } else {
        cb(new Error(`Invalid file type '.${ext}'. Allowed types: [${allowed.join(', ')}]`), false);
    }
};

// Multer Instance (5MB Limit)
const upload = multer({
    storage: storage,
    limits: { fileSize: 5 * 1024 * 1024 },
    fileFilter: fileFilter
});

// Upload Route
app.post('/api/upload/multiple-images', upload.array('images', 5), (req, res) => {
    if (!req.files || req.files.length === 0) {
        return res.status(400).json({ success: false, message: 'Please select at least one image to upload' });
    }
    res.status(200).json({
        success: true,
        message: 'Successfully uploaded ' + req.files.length + ' image(s)',
        files: req.files.map(f => ({ originalName: f.originalname, filename: f.filename, size: f.size, path: f.path }))
    });
});

// Error Handling Middleware for Multer
app.use((err, req, res, next) => {
    res.status(400).json({
        success: false,
        error: 'Upload Error',
        message: err.message
    });
});

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
    console.log(`Upload Folder: ${uploadDir}`);
    console.log(`API Endpoint:  http://localhost:${PORT}/api/upload/multiple-images`);
});
