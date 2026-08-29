const express = require('express');
const mongoose = require('mongoose');
const cors = require('cors');
const http = require('http');
const { Server } = require('socket.io');
const jwt = require('jsonwebtoken');
const bcrypt = require('bcryptjs');

const User = require('./models/User');
const Hospital = require('./models/Hospital');

const app = express();
const server = http.createServer(app);
const io = new Server(server, {
    cors: { origin: "*" }
});

app.use(express.json());
app.use(cors());

const JWT_SECRET = 'arogya_secret_key'; // In production, use env variable

// MongoDB Connection
mongoose.connect('mongodb://127.0.0.1:27017/arogya_db')
    .then(() => console.log('✅ Connected to MongoDB'))
    .catch(err => console.error('❌ MongoDB Connection Error:', err));

// Socket.IO
io.on('connection', (socket) => {
    console.log('🔌 User connected:', socket.id);
    socket.on('disconnect', () => console.log('🔌 User disconnected'));
});

// Authentication Middleware
const authenticateToken = (req, res, next) => {
    const authHeader = req.headers['authorization'];
    const token = authHeader && authHeader.split(' ')[1];
    if (!token) return res.sendStatus(401);

    jwt.verify(token, JWT_SECRET, (err, user) => {
        if (err) return res.sendStatus(403);
        req.user = user;
        next();
    });
};

// --- AUTH ROUTES ---

app.post('/api/auth/login', async (req, res) => {
    const { employeeId, password } = req.body;
    const user = await User.findOne({ employeeId });
    if (!user) return res.status(400).json({ message: 'User not found' });

    const validPassword = await bcrypt.compare(password, user.password);
    if (!validPassword) return res.status(400).json({ message: 'Invalid password' });

    const token = jwt.sign({ id: user._id, role: user.role }, JWT_SECRET, { expiresIn: '8h' });
    res.json({ token, role: user.role, name: user.name });
});

// --- PATIENT ROUTES ---

const Patient = require('./models/Patient'); // I need to create this file
app.post('/api/patients', authenticateToken, async (req, res) => {
    try {
        const patient = new Patient(req.body);
        const savedPatient = await patient.save();
        io.emit('queue_updated', { department: savedPatient.department });
        res.status(201).json(savedPatient);
    } catch (err) {
        res.status(400).json({ error: err.message });
    }
});

// Start Server
const PORT = 3000;
server.listen(PORT, '0.0.0.0', () => {
    console.log(`🚀 Arogya Backend running on http://localhost:${PORT}`);
});
