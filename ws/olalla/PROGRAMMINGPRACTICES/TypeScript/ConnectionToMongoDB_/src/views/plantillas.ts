import { Producto } from '../models/Producto.js';

const escapar = (t: unknown) =>
  String(t).replace(/[&<>"]/g, (c) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' })[c]!);

export function pagina(titulo: string, contenido: string, mensaje = ''): string {
  return `<!doctype html>
<html lang="es"><head><meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>${titulo} | Tienda Tech</title>
<style>
  body { margin: 0; font-family: system-ui, sans-serif; background: #eef2f6; color: #152238; }
  header { background: #152238; color: white; padding: 16px 24px; }
  nav { display: flex; flex-wrap: wrap; gap: 8px; margin-top: 10px; }
  nav a { color: white; text-decoration: none; padding: 8px 14px; border: 1px solid #52647f; border-radius: 6px; }
  nav a:hover, nav a:focus { background: #2563a8; }
  main { max-width: 640px; margin: 24px auto; padding: 0 16px; }
  form, li { background: white; padding: 16px; border-radius: 8px; }
  ul { list-style: none; padding: 0; } li { margin-bottom: 8px; }
  label { display: block; margin-bottom: 12px; }
  input, select, button { display: block; box-sizing: border-box; width: 100%; padding: 9px; margin-top: 4px; font: inherit; }
  button { background: #2563a8; color: white; border: 0; border-radius: 6px; cursor: pointer; }
  small { color: #52647f; overflow-wrap: anywhere; }
  .msg { background: #dcefe3; padding: 12px; border-radius: 6px; }
</style></head><body>
<header><strong>Tienda Tech</strong>
<nav><a href="/">Inicio</a><a href="/crear">Crear</a><a href="/listar">Listar</a><a href="/actualizar">Actualizar</a><a href="/eliminar">Eliminar</a></nav></header>
<main><h1>${titulo}</h1>
${mensaje ? `<p class="msg">${escapar(mensaje)}</p>` : ''}
${contenido}</main></body></html>`;
}

export const inicio = () => '<p>Elige una operación en el menú para administrar los productos.</p>';

export const formularioCrear = () => `<form method="post" action="/crear">
<label>Tipo<select name="tipo"><option value="LAPTOP">Laptop (+15%)</option><option value="SMARTPHONE">Smartphone (-10%)</option></select></label>
<label>Nombre<input name="nombre" required></label>
<label>Precio base<input name="precio" type="number" min="0" step="0.01" required></label>
<label>RAM en GB (solo laptop)<input name="ramGB" type="number" min="1"></label>
<label>Operador (solo smartphone)<input name="operador"></label>
<button>Guardar producto</button></form>`;

export function inventario(productos: Producto[]): string {
  if (productos.length === 0) return '<p>No hay productos registrados.</p>';
  return `<ul>${productos.map((p) =>
    `<li>${escapar(p.obtenerEspecificaciones())}<br><small>ID: ${p._id}</small></li>`).join('')}</ul>`;
}

function selector(productos: Producto[]): string {
  return `<label>Producto<select name="id" required>${productos.map((p) =>
    `<option value="${p._id}">${escapar(p.nombre)} (base $${escapar(p.precioBase)}, ${p._id})</option>`).join('')}</select></label>`;
}

export function formularioActualizar(productos: Producto[]): string {
  if (productos.length === 0) return inventario(productos);
  return `<form method="post" action="/actualizar">${selector(productos)}
<label>Nuevo precio base<input name="precio" type="number" min="0" step="0.01" required></label>
<button>Actualizar precio</button></form>`;
}

export function formularioEliminar(productos: Producto[]): string {
  if (productos.length === 0) return inventario(productos);
  return `<form method="post" action="/eliminar">${selector(productos)}<button>Eliminar producto</button></form>`;
}
