const mongoose = require('mongoose');

// Connect to Local MongoDB
mongoose.connect('mongodb://127.0.0.1:27017/arogya_db')
    .then(() => console.log('✅ Connected to MongoDB for seeding...'))
    .catch(err => console.error('❌ Connection Error:', err));

const PatientSchema = new mongoose.Schema({
    name: String,
    age: Number,
    phone: String,
    symptoms: String,
    department: String,
    registeredAt: { type: Date, default: Date.now }
});

const Patient = mongoose.model('Patient', PatientSchema);

const seedData = [
    { name: "John Doe", age: 45, phone: "9876543210", symptoms: "Fever, Cough", department: "General Medicine" },
    { name: "Jane Smith", age: 29, phone: "8765432109", symptoms: "Back Pain", department: "Orthopedics" },
    { name: "Rahul Kumar", age: 34, phone: "7654321098", symptoms: "Headache", department: "General Medicine" },
    { name: "Sneha Kapoor", age: 52, phone: "6543210987", symptoms: "Chest Pain", department: "Cardiology" }
];

async function seedDB() {
    try {
        await Patient.deleteMany({}); // Optional: Clears existing patients before seeding
        await Patient.insertMany(seedData);
        console.log('🚀 Successfully seeded 4 patients into MongoDB!');
        process.exit();
    } catch (err) {
        console.error(err);
        process.exit(1);
    }
}

seedDB();
