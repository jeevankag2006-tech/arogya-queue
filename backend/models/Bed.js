const mongoose = require('mongoose');

const BedSchema = new mongoose.Schema({
    hospitalId: { type: mongoose.Schema.Types.ObjectId, ref: 'Hospital' },
    roomNumber: String,
    category: { type: String, enum: ['ICU', 'HDU', 'GENERAL', 'PEDIATRIC', 'MATERNITY', 'ISOLATION'] },
    status: { type: String, enum: ['AVAILABLE', 'RESERVED', 'OCCUPIED', 'CLEANING', 'INSPECTION', 'READY', 'MAINTENANCE'], default: 'AVAILABLE' },
    hasVentilator: { type: Boolean, default: false },
    currentPatientId: { type: mongoose.Schema.Types.ObjectId, ref: 'Patient' }
}, { timestamps: true });

module.exports = mongoose.model('Bed', BedSchema);
