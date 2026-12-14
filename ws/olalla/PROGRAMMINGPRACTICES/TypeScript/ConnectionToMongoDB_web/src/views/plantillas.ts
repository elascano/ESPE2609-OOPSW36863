import { Producto } from '../models/Producto.js';

const escapar = (t: unknown) =>
  String(t).replace(/[&<>"]/g, (c) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' })[c]!);

export function pagina(titulo: string, contenido: string, mensaje = ''): string {
  return `<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>${titulo} | Tienda Tech</title>
  <style>
    body {
      margin: 0;
      font-family: system-ui, sans-serif;
      background-color: #eef2f6;
      color: #152238;
    }

    header {
      background-color: #152238;
      color: white;
      padding: 16px 24px;
    }

    nav {
      display: flex; 
      flex-wrap: wrap;
      gap: 8px; // Espacio entre enlaces
      margin-top: 10px;
    }

    nav a {
      color: white;
      text-decoration: none;
      padding: 8px 14px;
      border: 1px solid #52647f;
      border-radius: 6px;
    }

    nav a:hover,
    nav a:focus {
      background-color: #2563a8;
    }

    main {
      max-width: 640px;
      margin: 24px auto;
      padding: 0 16px;
    }

    form,
    li {
      background-color: white;
      padding: 16px;
      border-radius: 8px;
    }

    ul {
      list-style: none;
      padding: 0;
    }

    li {
      margin-bottom: 8px;
    }

    label {
      display: block;
      margin-bottom: 12px;
    }

    input,
    select,
    button {
      display: block;
      box-sizing: border-box;
      width: 100%;
      padding: 9px;
      margin-top: 4px;
      font: inherit;
    }

    button {
      background-color: #2563a8;
      color: white;
      border: none;
      border-radius: 6px;
      cursor: pointer;
    }

    small {
      color: #52647f;
      overflow-wrap: anywhere;
    }

    .msg {
      background-color: #dcefe3;
      padding: 12px;
      border-radius: 6px;
    }
  </style>
</head>
<body>

  <header>
    <strong>Tienda Tech</strong>
    <nav>
      <a href="/">Inicio</a>
      <a href="/crear">Crear</a>
      <a href="/listar">Listar</a>
      <a href="/actualizar">Actualizar</a>
      <a href="/eliminar">Eliminar</a>
    </nav>
  </header>

  <main>
    <h1>${titulo}</h1>
    ${mensaje ? `<p class="msg">${escapar(mensaje)}</p>` : ''}
    ${contenido}
  </main>

</body>
</html>`;
}

export const inicio = (): string => {
  return `
    <p>Elige una operación en el menú para administrar los productos.</p>
  `;
};

export const formularioCrear = (): string => {
  return `
    <form method="post" action="/crear">
      <label>
        Tipo
        <select name="tipo">
          <option value="LAPTOP">Laptop (+15%)</option>
          <option value="SMARTPHONE">Smartphone (-10%)</option>
        </select>
      </label>

      <label>
        Nombre
        <input type="text" name="nombre" required>
      </label>

      <label>
        Precio base
        <input type="number" name="precio" min="0" step="0.01" required>
      </label>

      <label>
        RAM en GB (solo laptop)
        <input type="number" name="ramGB" min="1">
      </label>

      <label>
        Operador (solo smartphone)
        <input type="text" name="operador">
      </label>

      <button type="submit">Guardar producto</button>
    </form>
  `;
};

export function inventario(productos: Producto[]): string {
  if (productos.length === 0) {
    return `
      <p>No hay productos registrados.</p>
    `;
  }

  const elementosLista = productos
    .map((p) => {
      return `
        <li>
          ${escapar(p.obtenerEspecificaciones())}
          <br>
          <small>ID: ${p._id}</small>
        </li>
      `;
    })
    .join('');

  return `
    <ul>
      ${elementosLista}
    </ul>
  `;
}

function selector(productos: Producto[]): string {
  const opciones = productos
    .map((p) => {
      return `
        <option value="${p._id}">
          ${escapar(p.nombre)} (base $${escapar(p.precioBase)}, ${p._id})
        </option>
      `;
    })
    .join('');

  return `
    <label>
      Producto
      <select name="id" required>
        ${opciones}
      </select>
    </label>
  `;
}

export function formularioActualizar(productos: Producto[]): string {
  if (productos.length === 0) {
    return inventario(productos);
  }

  return `
    <form method="post" action="/actualizar">
      ${selector(productos)}

      <label>
        Nuevo precio base
        <input type="number" name="precio" min="0" step="0.01" required>
      </label>

      <button type="submit">Actualizar precio</button>
    </form>
  `;
}

export function formularioEliminar(productos: Producto[]): string {
  if (productos.length === 0) {
    return inventario(productos);
  }

  return `
    <form method="post" action="/eliminar">
      ${selector(productos)}
      <button type="submit">Eliminar producto</button>
    </form>
  `;
}