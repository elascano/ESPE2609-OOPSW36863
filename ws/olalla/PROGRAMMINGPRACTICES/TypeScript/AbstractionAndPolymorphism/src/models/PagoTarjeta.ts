import { MetodoPago } from "./MetodoPago";

export class PagoTarjeta extends MetodoPago{
    private numeroTarjeta: string;

    constructor(monto: number, numeroTarjeta: string){
        super(monto);
        this.numeroTarjeta = numeroTarjeta;
    }

    public override validar(): boolean{
        const soloNumeros = /^\d{16}$/;
        return soloNumeros.test(this.numeroTarjeta);
    }

    public override procesar(): string {
        if(!this.validar()){
            throw new Error("Numero de tarjeta invalido. Debe tener 16 digitos")        
        }

        const comision = this.monto * 0.02;
        const total = this.monto + comision;
        const ultimosCuatro = this.numeroTarjeta.slice(-4);

        return `[TARJETA] Pago aprobado por $${total.toFixed(2)} ` +
                `(incluye $${comision.toFixed(2)} de comision) `  +
                `a la tarjeta ****${ultimosCuatro}.`
    }
}