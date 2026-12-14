export abstract class MetodoPago {

    protected monto: number;
    protected fecha: Date;
    
    constructor(monto: number) {
        if (monto <= 0){
            throw new Error("El monto debe ser mayor a cero");            
        }
        this.monto = monto;
        this.fecha = new Date();
    }

    public obtenerResumen(): string{
        return `Monto: $${this.monto.toFixed(2)} | Fecha: ${this.fecha.toLocaleTimeString()}`;        
    }

    public abstract validar(): boolean;
    public abstract procesar(): string;
}