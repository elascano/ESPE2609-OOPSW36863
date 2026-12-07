import express from "express";
const app = express();
const port = 4017;
app.get('/', (req, res) => {
    res.send("Welcome to my Server! from <i>Erick Revelo</i>");
});
app.listen(port, () => {
    console.log(`Erick's Server running at on port ${port}`);
});