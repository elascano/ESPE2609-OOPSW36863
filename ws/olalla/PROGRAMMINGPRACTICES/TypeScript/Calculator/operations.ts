export class Operations {

    public add(number1: number, number2: number): number {
        return number1 + number2;
    }

    public subtract(number1: number, number2: number): number {
        return number1 - number2;
    }

    public multiply(number1: number, number2: number): number {
        return number1 * number2;
    }

    public divide(dividend: number, divisor: number): number {

        if (divisor === 0) {
            throw new Error("No se puede dividir para cero.");
        }

        return dividend / divisor;
    }
}