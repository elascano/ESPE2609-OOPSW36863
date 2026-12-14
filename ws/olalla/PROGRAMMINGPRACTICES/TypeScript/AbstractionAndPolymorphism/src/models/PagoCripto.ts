import {MetodoPago} from "./MetodoPago"

export class PagoCripto extends MetodoPago{
    private walletAddress: string;

    constructor(monto: number, walletAddress: string){
        super(monto);
        this.walletAddress = walletAddress;
    }

    public override validar(): boolean{
        return this.walletAddress.startsWith("0x") && this.walletAddress.length > 10;
    }

    public override procesar(): string{
        if(!this.validar()){
            throw new Error("Dirección de wallet inválida. Debe iniciar con '0x' y tener más de 10 caracteres.")
        }

        return `[Cripto] Transferencia de $${this.monto.toFixed(2)} enviada a la red blockchain hacia ${this.walletAddress}.`;
    }
}