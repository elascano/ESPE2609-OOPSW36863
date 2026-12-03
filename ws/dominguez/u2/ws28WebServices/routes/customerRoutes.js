const express = require("express");
const customer = require("../models/customer");
const router = express.Router();

//Get all Customers
router.get("/customer", async (req, res) => {
    try {
        const customers = await customer.find();
        res.json(customers);
    } catch (err) {
        res.status(500).json({ message: err.message });
    }
});


// Create a Customer
router.post("/customer", async (req, res) => {
    try {
        const newCustomer = new customer(req.body);
        const saved = await newCustomer.save();
        res.status(201).json(saved);
    } catch (err) {
        res.status(400).json({ message: err.message });
    }
});

// Update a Customer
router.put("/customer/:id", async (req, res) => {
    try {
        const updated = await customer.findByIdAndUpdate(
            req.params.id,
            req.body,
            { new: true, runValidators: true }
        );
        if (!updated) return res.status(404).json({ message: "Customer not found" });
        res.json(updated);
    } catch (err) {
        res.status(400).json({ message: err.message });
    }
});

// Delete a Customer
router.delete("/customer/:id", async (req, res) => {
    try {
        const deleted = await customer.findByIdAndDelete(req.params.id);
        if (!deleted) return res.status(404).json({ message: "Customer not found" });
        res.json({ message: "Customer deleted" });
    } catch (err) {
        res.status(500).json({ message: err.message });
    }
});

module.exports = router;