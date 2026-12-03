# Java (Spring Boot 3 + Spring Data MongoDB)  — requiere JDK 17+

    # Windows (PowerShell):
    $env:MONGODB_URI="mongodb+srv://USUARIO:CLAVE@cluster0.xoxdfsg.mongodb.net/OOPStore?retryWrites=true&w=majority&appName=Cluster0"
    mvn spring-boot:run

En NetBeans: abre la carpeta como proyecto Maven y define MONGODB_URI en
Project Properties > Actions > Run (Set Properties / env) o en tu sistema.

Rutas (igual que en Node): GET/POST /OOPStore/customer, PUT/DELETE /OOPStore/customer/{_id}
