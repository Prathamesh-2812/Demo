const express = require('express');
const multer = require('multer');
const path = require('path');
const fs = require('fs');

const app = express();
const PORT = 3000;

// Ensure upload directory exists
const uploadDir = path.join(__dirname, 'studentUploads');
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
    const allowed = ["pdf", "jpg", "jpeg", "png", "docx"];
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
app.post('/api/upload/student-document', upload.single('file'), (req, res) => {
    if (!req.file) {
        return res.status(400).json({ success: false, message: 'No file uploaded or file missing in request' });
    }
    res.status(200).json({
        success: true,
        message: 'File uploaded successfully to studentUploads/',
        file: {
            originalName: req.file.originalname,
            filename: req.file.filename,
            size: req.file.size + ' bytes',
            destination: req.file.destination
        }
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
    console.log(`API Endpoint:  http://localhost:${PORT}/api/upload/student-document`);
});
