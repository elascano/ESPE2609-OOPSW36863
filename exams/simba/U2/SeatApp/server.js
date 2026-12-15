import express from 'express';
import mongoose from 'mongoose';
import cors from 'cors';

const app = express();
app.use(cors());
app.use(express.json());

const MONGO_URI = 'mongodb+srv://disimba_db_user:ejYCuhCKC2DZHRzs@cluster0.8w9ejcs.mongodb.net/eatdb?retryWrites=true&w=majority';

mongoose.connect(MONGO_URI