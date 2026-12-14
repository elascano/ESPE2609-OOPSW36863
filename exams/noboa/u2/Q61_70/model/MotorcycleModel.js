import { Motorcycle } from "./Motorcycle.js";

export class MotorcycleModel {
  constructor() {
    this.motorcycles = [
      new Motorcycle("M01", "Yamaha MT-07", 8000, 9200),
      new Motorcycle("M02", "Kawasaki Ninja 400", 6000, 6900),
      new Motorcycle("M03", "Honda CB500F", 6800, 7820),
      new Motorcycle("M04", "Suzuki SV650", 7500, 8625),
      new Motorcycle("M05", "BMW G310R", 5200, 5980),
      new Motorcycle("M06", "KTM Duke 390", 5900, 6785)
    ];
    this.TAX_RATE = 0.15;
    this.MIN_STOCK_THRESHOLD = 5;
  }

  calculateFinalPrice(basePrice) {
    return +(basePrice * (1 + this.TAX_RATE)).toFixed(2);
  }

  calculateMonthlyInstallment(basePrice) {
    return +(basePrice / 12).toFixed(2);
  }

  create(id, model, basePrice) {
    if (this.motorcycles.some(m => m.id === id)) {
      throw new Error(`Motorcycle with ID ${id} already exists.`);
    }
    const computedFinalPrice = this.calculateFinalPrice(basePrice);
    const newMoto = new Motorcycle(id, model, basePrice, computedFinalPrice);
    this.motorcycles.push(newMoto);
    return newMoto;
  }

  findAll() {
    return this.motorcycles.map(moto => ({
      ...moto,
      monthlyInstallment: this.calculateMonthlyInstallment(moto.basePrice)
    }));
  }

  findById(id) {
    const moto = this.motorcycles.find(m => m.id === id);
    if (!moto) return null;
    return {
      ...moto,
      monthlyInstallment: this.calculateMonthlyInstallment(moto.basePrice)
    };
  }

  delete(id) {
    if (this.motorcycles.length <= this.MIN_STOCK_THRESHOLD) {
      throw new Error(`Cannot delete: Minimum showroom stock (${this.MIN_STOCK_THRESHOLD} motorcycles) reached.`);
    }
    const index = this.motorcycles.findIndex(m => m.id === id);
    if (index === -1) {
      throw new Error(`Motorcycle with ID ${id} not found.`);
    }
    return this.motorcycles.splice(index, 1)[0];
  }
}
