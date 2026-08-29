const mongoose = require('mongoose');

const PatientSchema = new mongoose.Schema({
    name: { type: String, required: true },
    age: { type: Number, required: true },
    gender: String,
    phone: { type: String, required: true },
    symptoms: String,
    department: String,
    status: { type: String, default: 'REGISTERED' }, // REGISTERED, TRIAGED, WITH_DOCTOR, COMPLETED
    registeredAt: { type: Date, default: Date.now }
}, { timestamps: true });

module.exports = mongoose.model('Patient', PatientSchema);
