import express from "express";
const app= express();
const port= 40022;

app.get('/', (req, res) =>{
    res.send('Welcome to my server Nohemi Tocagon!');
});

app.listen(port, ()=>{
    console.log(`Server is running on port ${port}`);
})
