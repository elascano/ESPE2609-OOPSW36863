DYLAN CUMBAJIN | STUDENT 3 | COUNTRIES | JAVA
Entrega de diseño: design/ contiene el diagrama MVC y el mockup con widgets.
La consigna asigna una sola pantalla: Find by ID (Read). No modifica datos.

Ejemplo opcional: Java 17 + Swing, base de datos local de muestra (SQLite).
Los países son ficticios. No se necesita cuenta de Atlas. Desde esta carpeta,
con JDK 17 y Maven instalados: mvn compile exec:java
La primera ejecución de Maven necesita Internet para descargar el driver.
También puedes abrir esta carpeta como proyecto Maven en NetBeans.
Prueba C01: Solandia, 1,250.5 km² y 125,050 ha. Prueba X99 y después un ID vacío.
La búsqueda lee id, nombre y una sola columna numérica: area_km2.
El esquema conserva el equivalente en hectáreas como columna generada, pero
findById no la consulta: el modelo calcula areaKm2 * 100 al presentar el resultado.

Visual Paradigm: abre design/Countries.vpp en tu instalación y confirma que
ves el diagrama Countries - Find by ID, con view, controller y model. Guarda
el proyecto desde Visual Paradigm antes de entregar. En caso de incompatibilidad
de versión, usa el PDF como guía para dibujarlo en tu versión o en papel,
según la alternativa que indica la consigna.
