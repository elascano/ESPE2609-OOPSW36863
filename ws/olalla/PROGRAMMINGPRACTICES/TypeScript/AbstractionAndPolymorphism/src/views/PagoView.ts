import * as readline from "readline";

export class PagoView {
    private rl: readline.Interface;

    constructor() {
        this.rl = readline.createInterface({
            input: process.stdin,
            output: process.stdout
        });
    }

    // Método auxiliar privado para convertir readline en una Promesa (como Scanner en Java)
    private preguntar(texto: string): Promise<string> {
        return new Promise((resolve) => {
            this.rl.question(texto, resolve);
        });
    }

    public async mostrarMenuPrincipal(): Promise<string> {
        console.log("\n===== SISTEMA DE PAGOS MVC =====");
        console.log("1. Pagar con Tarjeta");
        console.log("2. Pagar con Criptomonedas");
        console.log("3. Ver historial de pagos");
        console.log("4. Salir");
        return await this.preguntar("Seleccione una opción (1-4): ");
    }

    public async pedirMonto(): Promise<number> {
        const entrada = await this.preguntar("Ingrese el monto a pagar: ");
        return Number(entrada);
    }

    public async pedirDatoEspecifico(mensaje: string): Promise<string> {
        return await this.preguntar(mensaje);
    }

    public mostrarMensaje(mensaje: string): void {
        console.log(`\n✅ ${mensaje}`);
    }

    public mostrarError(error: string): void {
        console.log(`\n❌ Error: ${error}`);
    }

    public mostrarHistorial(resumenes: string[]): void {
        console.log("\n--- HISTORIAL DE TRANSACCIONES ---");
        if (resumenes.length === 0) {
            console.log("Aún no se han realizado pagos.");
            return;
        }
        resumenes.forEach((resumen, index) => {
            console.log(`${index + 1}. ${resumen}`);
        });
    }

    public cerrar(): void {
        this.rl.close();
    }
}