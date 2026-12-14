"use strict";
const API_URL = "/api/contacts";
let selectedId = null;
function getElement(id) {
    const el = document.getElementById(id);
    if (!el) {
        throw new Error(`Element with id "${id}" not found.`);
    }
    return el;
}
function getSelectedHobbies() {
    const select = getElement("hobbies");
    return Array.from(select.selectedOptions).map((opt) => opt.value);
}
function setSelectedHobbies(hobbies) {
    const select = getElement("hobbies");
    for (const opt of Array.from(select.options)) {
        opt.selected = hobbies.includes(opt.value);
    }
}
function readFormData() {
    return {
        firstname: getElement("firstname").value.trim(),
        lastname: getElement("lastname").value.trim(),
        isknown: getElement("isknown").checked,
        email: getElement("email").value.trim(),
        phone: getElement("phone").value.trim(),
        type: getElement("type").value,
        gender: getElement("gender").value,
        hobbies: getSelectedHobbies(),
        birthday: getElement("birthday").value,
        comments: getElement("comments").value.trim(),
    };
}
function fillForm(contact) {
    selectedId = contact.id;
    getElement("firstname").value = contact.firstname;
    getElement("lastname").value = contact.lastname;
    getElement("isknown").checked = contact.isknown;
    getElement("email").value = contact.email;
    getElement("phone").value = contact.phone;
    getElement("type").value = contact.type;
    getElement("gender").value = contact.gender;
    setSelectedHobbies(contact.hobbies);
    getElement("birthday").value = contact.birthday;
    getElement("comments").value = contact.comments;
}
function clearForm() {
    selectedId = null;
    getElement("contactForm").reset();
    setSelectedHobbies([]);
}
function renderTable(contacts) {
    const tbody = getElement("contactsBody");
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
async function loadContacts() {
    const fn = encodeURIComponent(getElement("searchFirstname").value.trim());
    const ln = encodeURIComponent(getElement("searchLastname").value.trim());
    const response = await fetch(`${API_URL}?firstname=${fn}&lastname=${ln}`);
    if (!response.ok) {
        return;
    }
    const contacts = (await response.json());
    renderTable(contacts);
}
getElement("btnAdd").addEventListener("click", async () => {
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
getElement("btnUpdate").addEventListener("click", async () => {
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
getElement("btnDelete").addEventListener("click", async () => {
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
getElement("btnClear").addEventListener("click", clearForm);
getElement("searchFirstname").addEventListener("input", () => {
    void loadContacts();
});
getElement("searchLastname").addEventListener("input", () => {
    void loadContacts();
});
window.addEventListener("DOMContentLoaded", () => {
    void loadContacts();
});
