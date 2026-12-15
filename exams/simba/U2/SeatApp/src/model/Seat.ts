export class Seat {
  public id: string;
  public row: string;
  public number: number;
  public category: string;
  public price: number;
  public totalPrice: number;

  constructor(row: string, number: number, category: string, price: number, id: string = '', totalPrice: number = 0) {
    this.id = id;
    this.row = row.trim().toUpperCase();
    this.number = number;
    this.category = category;
    this.price = price;

    if (totalPrice > 0) {
      this.totalPrice = totalPrice;
    } else {
      this.totalPrice = this.calculateTotal(0.15);
    }
  }

  public calculateTotal(taxRate: number): number {
    return Number((this.price * (1 + taxRate)).toFixed(2));
  }
}