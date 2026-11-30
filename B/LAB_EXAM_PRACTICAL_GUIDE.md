# 🎓 College Lab Exam Practical Guide (Zero to Output)
### कॉलेज लॅब परीक्षेसाठी स्क्रॅचपासून (From Scratch) प्रॅक्टिकल करण्याची स्टेप-बाय-स्टेप गाईड

---

## 📌 लॅबमध्ये बसल्यावर पहिली २ मिनिटे (Initial Setup)

कॉलेज लॅबमधील कॉम्प्युटरवर कोणतीही फाईल आधीपासून नसते. अशा वेळी डेस्कटॉप किंवा D: ड्राईव्हवर स्वतःचा एक फोल्डर बनवा:
1. VS Code उघडा $\rightarrow$ **File** $\rightarrow$ **Open Folder** $\rightarrow$ तुमचा फोल्डर सिलेक्ट करा.
2. `Ctrl + ~` दाबून **Terminal** उघडा आणि खालील कमांड्स रन करा:

```bash
# १. प्रोजेक्ट सुरू करा (package.json तयार होईल)
npm init -y

# २. लायब्ररी इन्स्टॉल करा:
# जर साधा प्रश्न असेल तर:
npm install express

# जर MongoDB / डेटाबेसचा प्रश्न असेल तर:
npm install express mongoose

# जर फाईल अपलोडचा प्रश्न असेल तर:
npm install express multer
```

---

## 🏗️ Step 1: मुख्य फाईल बनवा (`server.js`)

VS Code मध्ये एक नवीन फाईल बनवा: **`server.js`**

कोणताही प्रश्न आला तरी **पहिल्या ५ आणि शेवटच्या ३ ओळी** जगातल्या प्रत्येक Express कोडमध्ये **फिक्स (Fix)** असतात:

```javascript
const express = require('express');
const app = express();

// JSON डेटा स्वीकारण्यासाठी ही ओळ अनिवार्य आहे
app.use(express.json());

// ==========================================
// इथे मधोमध तुमच्या प्रश्नाचा कोड लिहायचा असतो
// ==========================================

app.listen(3000, () => {
    console.log("Server running on port 3000");
});
```

---

## 📝 Step 2: परीक्षेतील प्रश्नानुसार कोडचा प्रकार निवडा (फक्त १ प्रकार वापरा)

परीक्षेत तुम्हाला खालीलपैकी **एकच प्रकारचा** प्रश्न विचारला जातो:

---

### 🟢 प्रकार १: साधा राऊट्सचा प्रश्न (Assignment 3 सारखा)
> **प्रश्नाचे स्वरूप:** "Create a basic web server with GET routes for College / Student / Shopping info."

**`server.js` च्या मधोमध हा कोड लिहा:**
```javascript
app.get('/', (req, res) => {
    res.send("Welcome to College Portal");
});

app.get('/about', (req, res) => {
    res.send("About College: Established in 1995");
});

app.get('/courses', (req, res) => {
    res.send("Available Courses: Computer, IT, Mechanical, Civil");
});

app.get('/contact', (req, res) => {
    res.send("Contact Email: info@college.edu | Phone: 9876543210");
});
```

👉 **कसे टेस्ट करायचे व दाखवायचे:**
- टर्मिनलमध्ये चालवा: `node server.js`
- Google Chrome उघडा $\rightarrow$ `http://localhost:3000/about` किंवा `/courses` वर जा.
- स्क्रीनवर आऊटपुट आलेले परीक्षकाला दाखवा!

---

### 🟡 प्रकार २: Array वापरून CRUD REST API (Assignment 4, 5, 10 सारखा)
> **प्रश्नाचे स्वरूप:** "Create REST API for Mobile / Book / Employee using Express (GET, POST, PUT, DELETE)."

**`server.js` च्या मधोमध हा कोड लिहा:**
```javascript
// १. इन-मेमरी डेटा Array
let items = [
    { id: 1, name: "iPhone 15", price: 75000 },
    { id: 2, name: "Galaxy S24", price: 70000 }
];

// २. GET All - सर्व रेकॉर्ड्स मिळवणे (Status 200)
app.get('/api/items', (req, res) => {
    res.status(200).json(items);
});

// ३. GET By ID - एका रेकॉर्डचा डेटा (Status 200 / 404)
app.get('/api/items/:id', (req, res) => {
    const item = items.find(i => i.id == req.params.id);
    if (!item) return res.status(404).json({ message: "Record Not Found" });
    res.status(200).json(item);
});

// ४. POST - नवीन रेकॉर्ड ॲड करणे (Status 201)
app.post('/api/items', (req, res) => {
    const newItem = { id: items.length + 1, ...req.body };
    items.push(newItem);
    res.status(201).json({ message: "Created successfully", data: newItem });
});

// ५. PUT - रेकॉर्ड अपडेट करणे (Status 200)
app.put('/api/items/:id', (req, res) => {
    const item = items.find(i => i.id == req.params.id);
    if (!item) return res.status(404).json({ message: "Record Not Found" });
    Object.assign(item, req.body);
    res.status(200).json({ message: "Updated successfully", data: item });
});

// ६. DELETE - रेकॉर्ड काढणे (Status 200)
app.delete('/api/items/:id', (req, res) => {
    items = items.filter(i => i.id != req.params.id);
    res.status(200).json({ message: "Deleted successfully" });
});
```

👉 **कसे टेस्ट करायचे व दाखवायचे:**
1. टर्मिनलमध्ये चालवा: `node server.js`
2. **Postman उघडा:**
   - **GET:** `http://localhost:3000/api/items` $\rightarrow$ Send $\rightarrow$ `200 OK`
   - **POST:** `http://localhost:3000/api/items` $\rightarrow$ Body (raw JSON) टाका:
     ```json
     { "name": "OnePlus 12", "price": 65000 }
     ```
     $\rightarrow$ Send $\rightarrow$ खाली **`201 Created`** आल्याचे परीक्षकाला दाखवा!

---

### 🔴 प्रकार ३: MongoDB आणि Mongoose चा प्रश्न (Assignment 12, 13 सारखा)
> **प्रश्नाचे स्वरूप:** "Implement CRUD operations using MongoDB and Mongoose for Employee / Student."

**`server.js` च्या मधोमध हा कोड लिहा:**
```javascript
const mongoose = require('mongoose');

// १. MongoDB कनेक्शन
mongoose.connect('mongodb://127.0.0.1:27017/collegeDB')
    .then(() => console.log("Connected to MongoDB"))
    .catch(err => console.log("DB Error: " + err.message));

// २. Schema आणि Model तयार करा
const userSchema = new mongoose.Schema({
    id: { type: Number, required: true, unique: true },
    name: { type: String, required: true },
    email: { type: String, required: true },
    salary: Number
});
const User = mongoose.model('User', userSchema);

// ३. POST (डेटाबेसमध्ये सेव्ह करणे - Status 201)
app.post('/api/users', async (req, res) => {
    try {
        const newUser = new User(req.body);
        await newUser.save();
        res.status(201).json({ message: "Saved in MongoDB", data: newUser });
    } catch (err) {
        res.status(400).json({ error: err.message });
    }
});

// ४. GET (डेटाबेसमधून सर्व मिळवणे - Status 200)
app.get('/api/users', async (req, res) => {
    const users = await User.find();
    res.status(200).json(users);
});

// ५. DELETE (डेटाबेसमधून डिलीट करणे - Status 200)
app.delete('/api/users/:id', async (req, res) => {
    await User.findOneAndDelete({ id: req.params.id });
    res.status(200).json({ message: "Deleted from MongoDB" });
});
```

👉 **कसे टेस्ट करायचे व दाखवायचे:**
1. टर्मिनलमध्ये चालवा: `node server.js`
2. Postman मधून POST करा:
   ```json
   { "id": 101, "name": "Siddharth", "email": "sid@test.com", "salary": 60000 }
   ```
3. **MongoDB Compass** उघडा $\rightarrow$ `collegeDB` उघडा $\rightarrow$ `users` कलेक्शन उघडा $\rightarrow$ वर **Refresh (🔄)** बटण दाबा.
4. **परीक्षकाला दाखवा:** *"सर, Postman मधून सेव्ह केलेला डेटा इथे Compass मध्ये दिसतोय."*

---

### 🟣 प्रकार ४: Registration, Login आणि Password Encryption / JWT (Assignments 14, 15, 16)
> **प्रश्नाचे स्वरूप:** "Create Register & Login API with Password Encryption (bcrypt) or JWT Token."

```javascript
// Register
app.post('/api/register', async (req, res) => {
    const { name, email, password } = req.body;
    // जर bcrypt असेल तर: const hashedPassword = await bcrypt.hash(password, 10);
    res.status(201).json({ message: "User registered successfully" });
});

// Login
app.post('/api/login', (req, res) => {
    const { email, password } = req.body;
    // टोकन जनरेट: const token = jwt.sign({ email }, 'secret_key', { expiresIn: '1h' });
    res.status(200).json({ message: "Login successful", token: "sample_token_xyz" });
});
```

---

### 🔵 प्रकार ५: Multer File Upload चा प्रश्न (Assignment 19)
> **प्रश्नाचे स्वरूप:** "Create File Upload API using Multer."

```javascript
const multer = require('multer');

// फाईल कुठे आणि कोणत्या नावाने सेव्ह करायची
const upload = multer({ dest: 'uploads/' });

// File Upload POST Endpoint
app.post('/api/upload', upload.single('file'), (req, res) => {
    if (!req.file) return res.status(400).send("No file uploaded");
    res.status(200).json({
        message: "File uploaded successfully!",
        fileName: req.file.originalname,
        size: req.file.size
    });
});
```
👉 **Postman मध्ये:** Body $\rightarrow$ form-data $\rightarrow$ Key: `file` (Dropdown मधून File सिलेक्ट करा) $\rightarrow$ संगणकावरून कोणतीही फाईल निवडून Send करा!

---

## 🎯 Step 3: परीक्षकासमोर आऊटपुट दाखवण्याची योग्य पद्धत (Presentation)

परीक्षक तुमच्या कॉम्प्युटरजवळ आल्यावर खालीलप्रमाणे सांगा:

1. *"सर, मी Express चा सर्व्हर Port 3000 वर चालवला आहे."*
2. Postman मध्ये `Send` बटण दाबा आणि **Status Code** कडे बोट दाखवा:
   - *"हा बघा, GET चा Status `200 OK` आला आहे."*
   - *"नवीन रेकॉर्ड ॲड केल्यावर Status `201 Created` येतो."*
3. *(MongoDB असल्यास)* MongoDB Compass स्क्रीनवर आणा आणि म्हणा:
   - *"डेटाबेसमध्ये `collegeDB` मध्ये हा नवीन Document सेव्ह झाला आहे."*

---

## 🛠️ ५ सेकंदात सोडवायचे लॅबमधील प्रॉब्लेम्स (Quick Fixes):

| अडचण (Error) | काय करायचे? (Fix) |
|---|---|
| **`Error: listen EADDRINUSE :::3000`** | जुना सर्व्हर चालू राहिला आहे. टर्मिनलमध्ये **`Ctrl + C`** दाबा किंवा टर्मिनल उजव्या कोपऱ्यातील डस्टबिन आयकॉनवर क्लिक करून बंद करा आणि नवीन उघडा. |
| **`Cannot find module 'express'`** | तुम्ही ज्या फोल्डरमध्ये आहात तिथे express नाही. टर्मिनलमध्ये `npm install express` चालवा. |
| **`MongooseServerSelectionError`** | MongoDB चालू नाही. MongoDB Compass उघडून **Connect** करा म्हणजे सर्व्हर आपोआप जागा होतो. |
