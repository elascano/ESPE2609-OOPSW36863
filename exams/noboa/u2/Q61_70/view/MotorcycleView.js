export class MotorcycleView {
  constructor() {
    this.form = document.getElementById("create-form");
    this.idInput = document.getElementById("moto-id");
    this.modelInput = document.getElementById("moto-model");
    this.priceInput = document.getElementById("moto-price");
    this.output = document.getElementById("output");
  }

  bindCreateMotorcycle(handler) {
    this.form.addEventListener("submit", event => {
      event.preventDefault();
      handler(
        this.idInput.value.trim(),
        this.modelInput.value.trim(),
        parseFloat(this.priceInput.value)
      );
      this.form.reset();
    });
  }

  showMessage(message, isError = false) {
    this.output.style.color = isError ? "red" : "green";
    this.output.textContent = message;
  }

  renderList(motorcycles) {
    console.table(motorcycles);
  }
}
