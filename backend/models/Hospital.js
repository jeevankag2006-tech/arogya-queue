const mongoose = require('mongoose');

const HospitalSchema = new mongoose.Schema({
    name: { type: String, required: true },
    location: {
        type: { type: String, default: 'Point' },
        coordinates: [Number] // [longitude, latitude]
    },
    address: String,
    contact: String,
    status: { type: String, enum: ['GREEN', 'YELLOW', 'RED'], default: 'GREEN' },
    departments: [String],
    stats: {
        opdWaitTime: { type: Number, default: 0 },
        availableBeds: { type: Number, default: 0 },
        icuOccupancy: { type: Number, default: 0 },
        emergencyLoad: { type: Number, default: 0 }
    }
}, { timestamps: true });

HospitalSchema.index({ location: '2dsphere' });

module.exports = mongoose.model('Hospital', HospitalSchema);
