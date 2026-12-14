export class SplashView {
  public render(container: HTMLElement, onFinish: () => void): void {
    container.innerHTML = `
      <div class="card splash-card">
        <h1>CONTACTS BOOK</h1>
        <p class="subtitle">ESPE - Object Oriented Programming</p>
        <div class="progress-bar"><div class="progress-fill"></div></div>
        <p class="loading-text">Loading system...</p>
      </div>
    `;

    setTimeout(() => {
      onFinish();
    }, 2000);
  }
}