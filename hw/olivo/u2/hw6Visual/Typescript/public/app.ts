interface ContactRecord {
  id: string;
  firstname: string;
  lastname: string;
  isknown: boolean;
  email: string;
  phone: string;
  type: string;
  gender: string;
  hobbies: string[];
  birthday: string;
  comments: string;
}

const API_URL = "/api/contacts";
let selectedId: string | null = null;

function getElement<T extends HTMLElement>(id: string): T {
  const el = document.getElementById(id);
  if (!el) {
    throw new Error(`Element with id "${id}" not found.`);
  }
  return el as T;
}

function getSelectedHobbies(): string[] {
  const select = getElement<HTMLSelectElement>("hobbies");
  return Array.from(select.selectedOptions).map((opt) => opt.value);
}

function setSelectedHobbies(hobbies: string[]): void {
  const select = getElement<HTMLSelectElement>("hobbies");
  for (const opt of Array.from(select.options)) {
    opt.selected = hobbies.includes(opt.value);
  }
}

function readFormData(): Omit<ContactRecord, "id"> {
  return {
    firstname: getElement<HTMLInputElement>("firstname").value.trim(),
    lastname: getElement<HTMLInputElement>("lastname").value.trim(),
    isknown: getElement<HTMLInputElement>("isknown").checked,
    email: getElement<HTMLInputElement>("email").value.trim(),
    phone: getElement<HTMLInputElement>("phone").value.trim(),
    type: getElement<HTMLSelectElement>("type").value,
    gender: getElement<HTMLSelectElement>("gender").value,
    hobbies: getSelectedHobbies(),
    birthday: getElement<HTMLInputElement>("birthday").value,
    comments: getElement<HTMLTextAreaElement>("comments").value.trim(),
  };
}

function fillForm(contact: ContactRecord): void {
  selectedId = contact.id;
  getElement<HTMLInputElement>("firstname").value = contact.firstname;
  getElement<HTMLInputElement>("lastname").value = contact.lastname;
  getElement<HTMLInputElement>("isknown").checked = contact.isknown;
  getElement<HTMLInputElement>("email").value = contact.email;
  getElement<HTMLInputElement>("phone").value = contact.phone;
  getElement<HTMLSelectElement>("type").value = contact.type;
  getElement<HTMLSelectElement>("gender").value = contact.gender;
  setSelectedHobbies(contact.hobbies);
  getElement<HTMLInputElement>("birthday").value = contact.birthday;
  getElement<HTMLTextAreaElement>("comments").value = contact.comments;
}

function clearForm(): void {
  selectedId = null;
  getElement<HTMLFormElement>("contactForm").reset();
  setSelectedHobbies([]);
}

function renderTable(contacts: ContactRecord[]): void {
  const tbody = getElement<HTMLTableSectionElement>("contactsBody");
  tbody.innerHTML = "";

  for (const contact of contacts) {
    const tr = document.createElement("tr");

    const cells = [
      contact.firstname,
      contact.lastname,
      contact.isknown ? "Yes" : "No",
      contact.email,
      contact.phone,
      contact.type,
      contact.gender,
      contact.hobbies.join(", "),
      contact.birthday,
      contact.comments,
    ];

    for (const text of cells) {
      const td = document.createElement("td");
      td.textContent = text;
      tr.appendChild(td);
    }

    tr.addEventListener("click", () => fillForm(contact));
    tbody.appendChild(tr);
  }
}

async function loadContacts(): Promise<void> {
  const fn = encodeURIComponent(getElement<HTMLInputElement>("searchFirstname").value.trim());
  const ln = encodeURIComponent(getElement<HTMLInputElement>("searchLastname").value.trim());
  const response = await fetch(`${API_URL}?firstname=${fn}&lastname=${ln}`);
  if (!response.ok) {
    return;
  }
  const contacts = (await response.json()) as ContactRecord[];
  renderTable(contacts);
}

getElement<HTMLButtonElement>("btnAdd").addEventListener("click", async () => {
  const payload = readFormData();
  if (!payload.firstname || !payload.lastname) {
    alert("First Name and Last Name are required.");
    return;
  }

  const response = await fetch(API_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload),
  });

  if (response.ok) {
    clearForm();
    await loadContacts();
  }
});

getElement<HTMLButtonElement>("btnUpdate").addEventListener("click", async () => {
  if (!selectedId) {
    alert("Select a contact from the table first.");
    return;
  }

  const payload = readFormData();
  if (!payload.firstname || !payload.lastname) {
    alert("First Name and Last Name are required.");
    return;
  }

  const response = await fetch(`${API_URL}/${selectedId}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload),
  });

  if (response.ok) {
    clearForm();
    await loadContacts();
  }
});

getElement<HTMLButtonElement>("btnDelete").addEventListener("click", async () => {
  if (!selectedId) {
    alert("Select a contact from the table first.");
    return;
  }

  const response = await fetch(`${API_URL}/${selectedId}`, {
    method: "DELETE",
  });

  if (response.ok) {
    clearForm();
    await loadContacts();
  }
});

getElement<HTMLButtonElement>("btnClear").addEventListener("click", clearForm);
getElement<HTMLInputElement>("searchFirstname").addEventListener("input", () => {
  void loadContacts();
});
getElement<HTMLInputElement>("searchLastname").addEventListener("input", () => {
  void loadContacts();
});
window.addEventListener("DOMContentLoaded", () => {
  void loadContacts();
});