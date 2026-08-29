const mongoose = require('mongoose');
const bcrypt = require('bcryptjs');

const UserSchema = new mongoose.Schema({
    employeeId: { type: String, required: true, unique: true },
    password: { type: String, required: true },
    name: { type: String, required: true },
    role: {
        type: String,
        required: true,
        enum: [
            'SUPER_ADMIN', 'CITY_ADMIN', 'HOSPITAL_ADMIN',
            'DOCTOR', 'NURSE', 'PHARMACIST',
            'RECEPTIONIST', 'LAB_TECHNICIAN', 'PATIENT'
        ]
    },
    hospitalId: { type: mongoose.Schema.Types.ObjectId, ref: 'Hospital' },
    department: String,
    isActive: { type: Boolean, default: true }
}, { timestamps: true });

UserSchema.pre('save', async function(next) {
    if (!this.isModified('password')) return next();
    this.password = await bcrypt.hash(this.password, 10);
    next();
});

module.exports = mongoose.model('User', UserSchema);
