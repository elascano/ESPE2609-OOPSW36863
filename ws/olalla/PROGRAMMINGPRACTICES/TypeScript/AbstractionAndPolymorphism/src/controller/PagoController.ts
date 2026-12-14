import { MetodoPago } from "../models/MetodoPago";
import { PagoTarjeta } from "../models/PagoTarjeta";
import { PagoCripto } from "../models/PagoCripto";
import { PagoView } from "../views/PagoView";

export class PagoController {
    private view: PagoView;
    // POLIMORFISMO 1: Un arreglo del tipo abstracto padre que almacena distintas clases hijas
    private historial: MetodoPago[] = [];

    constructor(view: PagoView) {
        this.view = view;
    }

    public async iniciar(): Promise<void> {
        let continuar = true;

        while (continuar) {
            const opcion = await this.view.mostrarMenuPrincipal();

            switch (opcion) {
                case "1":
                    await this.gestionarPagoTarjeta();
                    break;
                case "2":
                    await this.gestionarPagoCripto();
                    break;
                case "3":
                    this.verHistorial();
                    break;
                case "4":
                    continuar = false;
                    this.view.mostrarMensaje("Saliendo del sistema...");
                    break;
                default:
                    this.view.mostrarError("Opción no válida. Intente nuevamente.");
                    break;
            }
        }

        this.view.cerrar();
    }

    private async gestionarPagoTarjeta(): Promise<void> {
        try {
            const monto = await this.view.pedirMonto();
            if (isNaN(monto)) throw new Error("El monto debe ser un número válido.");

            const tarjeta = await this.view.pedirDatoEspecifico("Ingrese los 16 dígitos de su tarjeta: ");

            // Instanciamos la clase hija
            const pago: MetodoPago = new PagoTarjeta(monto, tarjeta);
            this.ejecutarTransaccion(pago);
        } catch (error) {
            if (error instanceof Error) {
                this.view.mostrarError(error.message);
            }
        }
    }

    private async gestionarPagoCripto(): Promise<void> {
        try {
            const monto = await this.view.pedirMonto();
            if (isNaN(monto)) throw new Error("El monto debe ser un número válido.");

            const wallet = await this.view.pedirDatoEspecifico("Ingrese su dirección de wallet (0x...): ");

            // Instanciamos la otra clase hija
            const pago: MetodoPago = new PagoCripto(monto, wallet);
            this.ejecutarTransaccion(pago);
        } catch (error) {
            if (error instanceof Error) {
                this.view.mostrarError(error.message);
            }
        }
    }

    // POLIMORFISMO 2: Recibe cualquier subclase de MetodoPago y ejecuta su comportamiento específico
    private ejecutarTransaccion(metodo: MetodoPago): void {
        const resultado = metodo.procesar(); // Llamada polimórfica
        this.historial.push(metodo);         // .push() equivale a .add() en Java List
        this.view.mostrarMensaje(resultado);
    }

    private verHistorial(): void {
        // .map() transforma cada objeto MetodoPago en su texto resumen (como .stream().map() en Java)
        const resumenes = this.historial.map(pago => pago.obtenerResumen());
        this.view.mostrarHistorial(resumenes);
    }
}