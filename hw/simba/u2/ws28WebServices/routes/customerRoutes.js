const express = require("express");
const Customer = require("../models/customers");
const router = express.Router();

router.get("/customers", async (req, res) => {
    try {
        const customers = await Customer.find();
        res.json(customers);
    } catch (err) {
        res.status(500).json({ message: err.message });
    }
});

router.get("/customer/:id", async (req, res) => {
    try {
        const customerObject = await Customer.findOne({ id: req.params.id });
        if (customerObject == null) {
            res.status(404).json({ status: 404, message: "Customer not found" });
        } else {
            res.json(customerObject);
        }
    } catch (error) {
        res.status(500).json({ message: error.message });
    }
});

module.exports = router;