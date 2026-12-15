import { Seat } from '../model/Seat';

export class SeatController {
  private seats: Seat[] = [];
  private mongoApiUrl: string = 'http://localhost:3000/api/seats';

  public validateInput(row: string, number: number, price: number): boolean {
    return row.trim() !== '' && number > 0 && price > 0;
  }

  public async createSeat(row: string, number: number, category: string, price: number): Promise<boolean> {
    if (!this.validateInput(row, number, price)) {
      return false;
    }

    const seat = new Seat(row, number, category, price);
    const res = await fetch(this.mongoApiUrl, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        row: seat.row,
        number: seat.number,
        category: seat.category,
        price: seat.price,
        totalPrice: seat.totalPrice
      })
    });

    return res.ok;
  }

  public async getAllSeats(): Promise<Seat[]> {
    const res = await fetch(this.mongoApiUrl);
    const data = await res.json();

    this.seats = data.map((s: any) => {
      return new Seat(s.row, s.number, s.category, s.price, s._id, s.totalPrice);
    });

    return this.seats;
  }

  public async deleteSeat(id: string): Promise<boolean> {
    const res = await fetch(`${this.mongoApiUrl}/${id}`, {
      method: 'DELETE'
    });
    return res.ok;
  }
}