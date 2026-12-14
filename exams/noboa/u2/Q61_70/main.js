import { MotorcycleModel } from "./model/MotorcycleModel.js";
import { MotorcycleView } from "./view/MotorcycleView.js";
import { MotorcycleController } from "./controller/MotorcycleController.js";

const app = new MotorcycleController(new MotorcycleModel(), new MotorcycleView());
