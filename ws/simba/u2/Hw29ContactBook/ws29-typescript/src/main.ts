import "./style.css";
import { ContactController } from "./controller/ContactController";
import { SplashView } from "./view/SplashView";
import { LoginView } from "./view/LoginView";
import { MainMenuView } from "./view/MainMenuView";
import { ContactsView } from "./view/ContactsView";

const app = document.querySelector<HTMLDivElement>("#app")!;
const controller = new ContactController();

const splashView = new SplashView();
const loginView = new LoginView();
const mainMenuView = new MainMenuView();
const contactsView = new ContactsView(controller);

function showContacts() {
  contactsView.render(app, showMainMenu);
}

function showMainMenu() {
  mainMenuView.render(app, showContacts, showLogin);
}

function showLogin() {
  loginView.render(app, showMainMenu);
}

splashView.render(app, showLogin);