// ContactBook - versión en JavaScript.
// Equivale al proyecto Java Swing:
// Splash -> Login -> Menú -> Formulario de contactos (con validaciones).

// ------------------------------------------------------------------ Modelo
class Contact {
  constructor(id, firstName, lastName, email, isKnown, cellPhoneNumber,
              type, gender, hobbies, instagram, birthDate) {
    this.id = id;
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.isKnown = isKnown;
    this.cellPhoneNumber = cellPhoneNumber;
    this.type = type;           // Friend / Family member / Job mate / Team mate
    this.gender = gender;       // 'M' o 'F'
    this.hobbies = hobbies;     // arreglo de strings
    this.instagram = instagram;
    this.birthDate = birthDate; // Date
  }

  // Igual que toString() en Java: la fecha va como dd/MM/yyyy, sin hora
  toString() {
    return `id=${this.id}, firstName=${this.firstName}, lastName=${this.lastName}\n` +
           `, email=${this.email}, isKnown=${this.isKnown}\n` +
           `, cellPhoneNumber=${this.cellPhoneNumber}, type=${this.type}\n` +
           `, gender=${this.gender}, hobbies=[${this.hobbies.join(", ")}]\n` +
           `, instagram=${this.instagram}, birthDate=${formatDate(this.birthDate)}}`;
  }
}

// ----------------------------------------------------------- Validaciones
const NAME_RE = /^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$/;
const EMAIL_RE = /^[\w.+-]+@[\w-]+(\.[\w-]+)+$/;
const PHONE_RE = /^\d{10}$/;
const ID_RE = /^\d+$/;

function formatDate(date) {
  const dd = String(date.getDate()).padStart(2, "0");
  const mm = String(date.getMonth() + 1).padStart(2, "0");
  return `${dd}/${mm}/${date.getFullYear()}`;
}

// dd/MM/yyyy estricto: devuelve null si el formato o la fecha no son válidos
// (por ejemplo 32/13/2000 o 29/02/2001).
function parseDate(text) {
  const match = /^(\d{2})\/(\d{2})\/(\d{4})$/.exec(text);
  if (!match) return null;
  const day = Number(match[1]);
  const month = Number(match[2]);
  const year = Number(match[3]);
  const date = new Date(year, month - 1, day);
  const valid = date.getFullYear() === year &&
                date.getMonth() === month - 1 &&
                date.getDate() === day;
  return valid ? date : null;
}

// ------------------------------------------------------------ Navegación
const screens = ["splash", "login", "menu", "form", "closed"];

function show(name) {
  screens.forEach(id => {
    document.getElementById(id).hidden = (id !== name);
  });
  // el menú solo aparece en la pantalla principal
  document.getElementById("menubar").hidden = (name !== "menu");
  document.querySelectorAll(".menu").forEach(m => m.removeAttribute("open"));
}

let splashFromMenu = false; // mismo "flag" fromMenu de la versión Java

function showSplash(fromMenu) {
  splashFromMenu = fromMenu;
  show("splash");
}

function closeApp() {
  window.close();   // solo funciona si la ventana la abrió un script
  show("closed");
}

const $ = id => document.getElementById(id);

// Splash: desde el menú vuelve al menú; en el primer arranque va al login
$("splashContinue").addEventListener("click", () => {
  show(splashFromMenu ? "menu" : "login");
});

// ------------------------------------------------------------------ Login
const USER = "Mateo";
const PASSWORD = "Dominguez";

function login() {
  if ($("userName").value === USER && $("password").value === PASSWORD) {
    show("menu");
  } else {
    alert("Wrong user name or password");
  }
}

$("loginBtn").addEventListener("click", login);
$("loginCancel").addEventListener("click", closeApp);
$("password").addEventListener("keydown", e => { if (e.key === "Enter") login(); });

// ------------------------------------------------------------------- Menú
$("menuAbout").addEventListener("click", () => showSplash(true));
$("menuExit").addEventListener("click", closeApp);
$("menuAdd").addEventListener("click", () => show("form"));

// ------------------------------------------------------------- Formulario
function fail(message, fieldId) {
  alert(message);
  $(fieldId).focus();
}

function save() {
  const idText = $("id").value.trim();
  const firstName = $("firstName").value.trim();
  const lastName = $("lastName").value.trim();
  const email = $("email").value.trim();
  const cellPhoneNumber = $("cellPhoneNumber").value.trim();
  const instagram = $("instagram").value.trim();
  const birthText = $("birthDate").value.trim();

  // ---- Validaciones (igual que en la versión Java) ----
  if (!ID_RE.test(idText)) return fail("El ID debe contener solo números.", "id");
  if (!NAME_RE.test(firstName)) return fail("El nombre solo debe tener letras.", "firstName");
  if (!NAME_RE.test(lastName)) return fail("El apellido solo debe tener letras.", "lastName");
  if (!EMAIL_RE.test(email)) return fail("El correo no es válido (ejemplo: nombre@correo.com).", "email");
  if (!PHONE_RE.test(cellPhoneNumber)) return fail("El celular debe tener 10 dígitos numéricos.", "cellPhoneNumber");

  const birthDate = parseDate(birthText);
  if (birthDate === null) {
    return fail("La fecha debe tener el formato dd/MM/yyyy (ejemplo: 25/03/2002).", "birthDate");
  }

  const hobbies = Array.from($("hobbies").selectedOptions).map(o => o.value);

  const contact = new Contact(
    Number(idText), firstName, lastName, email, $("isKnown").checked,
    cellPhoneNumber, $("type").value, $("gender").value, hobbies,
    instagram, birthDate
  );

  alert(contact.toString());   // equivale a JOptionPane.showMessageDialog
}

function clearForm() {
  ["id", "firstName", "lastName", "email", "cellPhoneNumber",
   "instagram", "birthDate", "comments"].forEach(id => { $(id).value = ""; });
  $("isKnown").checked = false;
  Array.from($("hobbies").options).forEach(o => { o.selected = false; });
}

$("saveBtn").addEventListener("click", save);
$("cancelBtn").addEventListener("click", clearForm);
$("returnBtn").addEventListener("click", () => show("menu"));

// ------------------------------------------------------------------ Inicio
showSplash(false);
