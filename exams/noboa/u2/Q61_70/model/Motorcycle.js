export class Motorcycle {
  constructor(id, model, basePrice, finalPrice = 0) {
    this.id = id;
    this.model = model;
    this.basePrice = parseFloat(basePrice);
    this.finalPrice = parseFloat(finalPrice);
  }
}
