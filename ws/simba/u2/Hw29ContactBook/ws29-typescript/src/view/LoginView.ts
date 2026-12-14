export class LoginView {
  public render(container: HTMLElement, onLoginSuccess: () => void): void {
    container.innerHTML = `
      <div class="card login-card">
        <h2>User Login</h2>
        <form id="loginForm">
          <div class="form-group">
            <label for="username">Username:</label>
            <input type="text" id="username" value="danilo" required />
          </div>
          <div class="form-group">
            <label for="password">Password:</label>
            <input type="password" id="password" value="1234" required />
          </div>
          <p id="loginError" class="error-msg"></p>
          <button type="submit" class="btn btn-primary">Accept</button>
        </form>
      </div>
    `;

    const form = document.getElementById("loginForm") as HTMLFormElement;
    form.addEventListener("submit", (e) => {
      e.preventDefault();
      const user = (document.getElementById("username") as HTMLInputElement).value.trim();
      const pass = (document.getElementById("password") as HTMLInputElement).value.trim();
      const errorMsg = document.getElementById("loginError") as HTMLParagraphElement;

      if ((user === "danilo" && pass === "1234") || (user === "admin" && pass === "1234")) {
        onLoginSuccess();
      } else {
        errorMsg.textContent = "Invalid username or password";
      }
    });
  }
}