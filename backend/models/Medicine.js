const mongoose = require('mongoose');

const MedicineSchema = new mongoose.Schema({
    hospitalId: { type: mongoose.Schema.Types.ObjectId, ref: 'Hospital' },
    name: { type: String, required: true },
    genericName: String,
    stock: { type: Number, default: 0 },
    unit: String,
    status: { type: String, enum: ['NORMAL', 'LOW', 'CRITICAL', 'OUT_OF_STOCK'], default: 'NORMAL' },
    category: { type: String }, // ABC/VED
    expiryDate: Date,
    minStock: { type: Number, default: 100 }
}, { timestamps: true });

module.exports = mongoose.model('Medicine', MedicineSchema);
