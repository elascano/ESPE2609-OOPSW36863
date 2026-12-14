export class MainMenuView {
  public render(
    container: HTMLElement,
    onOpenContacts: () => void,
    onLogout: () => void
  ): void {
    container.innerHTML = `
      <div class="card menu-card">
        <nav class="navbar">
          <span class="brand">Danilo's Contacts Book</span>
          <div class="nav-actions">
            <button id="navContacts" class="btn-link">Manage Contacts</button>
            <button id="navExit" class="btn-link danger">Exit</button>
          </div>
        </nav>
        <div class="menu-body">
          <h2>Welcome to Contacts Book</h2>
          <button id="btnOpenContacts" class="btn btn-primary btn-lg">Open Contacts Manager</button>
        </div>
      </div>
    `;

    document.getElementById("navContacts")?.addEventListener("click", onOpenContacts);
    document.getElementById("btnOpenContacts")?.addEventListener("click", onOpenContacts);
    document.getElementById("navExit")?.addEventListener("click", onLogout);
  }
}