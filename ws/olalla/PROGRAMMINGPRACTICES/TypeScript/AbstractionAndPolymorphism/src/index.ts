import { PagoView } from "./views/PagoView";
import { PagoController } from "./controller/PagoController";

const vista = new PagoView();
const controlador = new PagoController(vista);

controlador.iniciar();
/*
PARA EJECUTAR EL PROYECTO, SIGO ESTOS PASOS:
npm init -y
npm install -D typescript ts-node @types/node
npx tsc --init
npm install
npm start
*/