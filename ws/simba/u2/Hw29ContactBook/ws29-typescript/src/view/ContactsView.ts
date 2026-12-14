import { ContactController } from "../controller/ContactController";
import type { Contact } from "../model/Contact";

export class ContactsView {
  private controller: ContactController;

  constructor(controller: ContactController) {
    this.controller = controller;
  }

  public render(container: HTMLElement, onBackToMenu: () => void): void {
    container.innerHTML = `
      <div class="card contacts-card">
        <h2>CONTACTS</h2>
        <div class="form-grid">
          <div class="col">
            <div class="form-group">
              <label>Id:</label>
              <input type="number" id="txtId" />
            </div>
            <div class="form-group">
              <label>First Name:</label>
              <input type="text" id="txtFirstName" />
            </div>
            <div class="form-group">
              <label>Last Name:</label>
              <input type="text" id="txtLastName" />
            </div>
            <div class="form-group">
              <label>Age:</label>
              <input type="number" id="txtAge" />
            </div>
            <div class="form-group">
              <label>Type:</label>
              <select id="cmbType">
                <option value="Family">Family</option>
                <option value="Friend">Friend</option>
                <option value="Job">Job</option>
                <option value="Unknown">Unknown</option>
              </select>
            </div>
            <div class="form-group">
              <label>Sex:</label>
              <div class="radio-group">
                <label><input type="radio" name="sex" value="Male" checked /> Male</label>
                <label><input type="radio" name="sex" value="Female" /> Female</label>
              </div>
            </div>
          </div>

          <div class="col">
            <div class="form-group">
              <label>Hobbies:</label>
              <select id="lstHobbies" multiple size="5">
                <option value="Programming">Programming</option>
                <option value="Gaming">Gaming</option>
                <option value="Soccer">Soccer</option>
                <option value="Music">Music</option>
                <option value="Reading">Reading</option>
              </select>
            </div>
            <div class="form-group">
              <label>Comments:</label>
              <textarea id="txtComments" rows="4"></textarea>
            </div>
          </div>
        </div>

        <div class="btn-row">
          <button id="btnSave" class="btn btn-success">Save</button>
          <button id="btnFind" class="btn btn-primary">Find by Id</button>
          <button id="btnDelete" class="btn btn-danger">Delete</button>
          <button id="btnClear" class="btn btn-secondary">Clear</button>
          <button id="btnBack" class="btn btn-dark">Back to Menu</button>
        </div>

        <div class="table-wrapper">
          <table>
            <thead>
              <tr>
                <th>Id</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Age</th>
                <th>Type</th>
                <th>Sex</th>
                <th>Hobbies</th>
                <th>Comments</th>
              </tr>
            </thead>
            <tbody id="contactsTableBody"></tbody>
          </table>
        </div>
      </div>
    `;

    this.refreshTable();

    document.getElementById("btnSave")?.addEventListener("click", () => this.saveContact());
    document.getElementById("btnFind")?.addEventListener("click", () => this.findContact());
    document.getElementById("btnDelete")?.addEventListener("click", () => this.deleteContact());
    document.getElementById("btnClear")?.addEventListener("click", () => this.clearFields());
    document.getElementById("btnBack")?.addEventListener("click", onBackToMenu);
  }

  private refreshTable(): void {
    const tbody = document.getElementById("contactsTableBody") as HTMLTableSectionElement;
    tbody.innerHTML = "";

    this.controller.getAll().forEach((c) => {
      const row = document.createElement("tr");
      row.innerHTML = `
        <td>${c.id}</td>
        <td>${c.firstName}</td>
        <td>${c.lastName}</td>
        <td>${c.age}</td>
        <td>${c.contactType}</td>
        <td>${c.sex}</td>
        <td>${c.hobbies.join(", ")}</td>
        <td>${c.comments}</td>
      `;
      tbody.appendChild(row);
    });
  }

  private saveContact(): void {
    const id = Number((document.getElementById("txtId") as HTMLInputElement).value);
    const firstName = (document.getElementById("txtFirstName") as HTMLInputElement).value.trim();
    const lastName = (document.getElementById("txtLastName") as HTMLInputElement).value.trim();
    const age = Number((document.getElementById("txtAge") as HTMLInputElement).value);
    const contactType = (document.getElementById("cmbType") as HTMLSelectElement).value;
    const sex = (document.querySelector('input[name="sex"]:checked') as HTMLInputElement).value;
    const hobbiesSelect = document.getElementById("lstHobbies") as HTMLSelectElement;
    const hobbies = Array.from(hobbiesSelect.selectedOptions).map((opt) => opt.value);
    const comments = (document.getElementById("txtComments") as HTMLTextAreaElement).value.trim();

    if (!id || !firstName || !lastName || !age) {
      alert("Id, First Name, Last Name, and Age are required.");
      return;
    }

    const newContact: Contact = { id, firstName, lastName, age, contactType, sex, hobbies, comments };

    if (this.controller.addContact(newContact)) {
      alert("Contact saved successfully!");
      this.refreshTable();
      this.clearFields();
    } else {
      alert(`Contact with ID ${id} already exists.`);
    }
  }

  private findContact(): void {
    const id = Number((document.getElementById("txtId") as HTMLInputElement).value);
    if (!id) {
      alert("Enter a valid numeric ID to search.");
      return;
    }

    const contact = this.controller.findById(id);
    if (contact) {
      this.clearFields();
      (document.getElementById("txtId") as HTMLInputElement).value = String(contact.id);
      (document.getElementById("txtFirstName") as HTMLInputElement).value = contact.firstName;
      (document.getElementById("txtLastName") as HTMLInputElement).value = contact.lastName;
      (document.getElementById("txtAge") as HTMLInputElement).value = String(contact.age);
      (document.getElementById("cmbType") as HTMLSelectElement).value = contact.contactType;
      const radio = document.querySelector(`input[name="sex"][value="${contact.sex}"]`) as HTMLInputElement;
      if (radio) radio.checked = true;
      (document.getElementById("txtComments") as HTMLTextAreaElement).value = contact.comments;
    } else {
      alert(`No contact found with ID ${id}`);
    }
  }

  private deleteContact(): void {
    const id = Number((document.getElementById("txtId") as HTMLInputElement).value);
    if (!id) {
      alert("Enter a valid numeric ID to delete.");
      return;
    }

    if (this.controller.deleteContact(id)) {
      alert("Contact deleted.");
      this.refreshTable();
      this.clearFields();
    } else {
      alert("Contact ID not found.");
    }
  }

  private clearFields(): void {
    (document.getElementById("txtId") as HTMLInputElement).value = "";
    (document.getElementById("txtFirstName") as HTMLInputElement).value = "";
    (document.getElementById("txtLastName") as HTMLInputElement).value = "";
    (document.getElementById("txtAge") as HTMLInputElement).value = "";
    (document.getElementById("cmbType") as HTMLSelectElement).selectedIndex = 0;
    (document.querySelector('input[name="sex"][value="Male"]') as HTMLInputElement).checked = true;
    const hobbiesSelect = document.getElementById("lstHobbies") as HTMLSelectElement;
    Array.from(hobbiesSelect.options).forEach((opt) => (opt.selected = false));
    (document.getElementById("txtComments") as HTMLTextAreaElement).value = "";
  }
}