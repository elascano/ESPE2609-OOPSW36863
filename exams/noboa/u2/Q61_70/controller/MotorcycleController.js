export class MotorcycleController {
  constructor(model, view) {
    this.model = model;
    this.view = view;
    this.view.bindCreateMotorcycle(this.handleCreate.bind(this));
  }

  handleCreate(id, modelName, basePrice) {
    try {
      const created = this.model.create(id, modelName, basePrice);
      this.view.showMessage(
        `Saved! ${created.model} (ID: ${created.id}) | Base: $${created.basePrice} -> Final Price (+15% tax): $${created.finalPrice}`
      );
      this.view.renderList(this.model.findAll());
    } catch (error) {
      this.view.showMessage(error.message, true);
    }
  }

  handleListAll() {
    const list = this.model.findAll();
    this.view.renderList(list);
    return list;
  }

  handleFindById(id) {
    return this.model.findById(id);
  }

  handleDelete(id) {
    try {
      const deleted = this.model.delete(id);
      this.view.showMessage(`Deleted motorcycle: ${deleted.model} (ID: ${deleted.id})`);
    } catch (error) {
      this.view.showMessage(error.message, true);
    }
  }
}
