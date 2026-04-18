# Prueba Técnica

¡Buen día! Le presento mi prueba técnica. Fue desarrollado con Java 8 y Spring Boot 2 siguiendo una arquitectura MVC, implementando una arquitectura de capas y la lógica necesaria para la administración de clientes y consignatarios. Se construyeron servicios, controladores y repositorios para realizar operaciones de consulta, alta y actualización, utilizando PostgreSQL como base de datos y Stored Procedures para encapsular la lógica de persistencia. Además, se integraron validaciones del lado del cliente (frontend), como del lado del servidor (backend), y endpoints consumidos mediante peticiones AJAX desde la interfaz web.

---
## 🚀 Tecnologías utilizadas

| Tecnología  | Versión | Uso                   |
| ----------- | ------- | --------------------- |
| Java        | 8       | Lenguaje principal    |
| Spring Boot | 2       | Framework backend     |
| Spring MVC  | -       | Arquitectura MVC      |
| Thymeleaf   | -       | Renderizado de vistas |
| Bootstrap   | 5       | Diseño y estilos      |
| jQuery      | 3       | AJAX y validaciones   |
| PostgreSQL  | 14      | Base de datos         |
| HikariCP    | -       | Pool de conexiones    |

---
## 💡 Decisiones técnicas

* En el backend se utilizó Spring Boot 2 siguiendo una arquitectura en capas (Controller/Service/ Repository) para mantener separada la lógica de presentación, negocio y acceso a datos.
* La lógica de negocio se centralizó en la capa Service para evitar duplicación de código y facilitar futuras modificaciones o pruebas.
* Se implementó manejo de excepciones en el backend para devolver mensajes claros al frontend cuando ocurre un error de validación o de base de datos.
* Las validaciones principales también se realizaron del lado del servidor para garantizar integridad de datos, incluso si el usuario omite o modifica las validaciones del frontend.
* Toda la persistencia se realizó mediante Stored Procedures, evitando consultas SQL directas desde Java.
* HikariCP fue utilizado como pool de conexiones por estar integrado en Spring Boot 2 y ofrecer buen rendimiento.
* Se utilizó Thymeleaf porque el requerimiento solicitaba una aplicación Dynamic Web bajo arquitectura MVC.
* Se utilizaron DTOs (Data Transfer Objects) como buena práctica para desacoplar las entidades de persistencia de los objetos expuestos al frontend. Esto permite controlar exactamente qué información se envía o recibe, evitar exponer campos sensibles y facilitar cambios futuros en la estructura interna de las entidades sin afectar la API.
* Para convertir entre entidades y DTOs se utilizó MapStruct, generando automáticamente los mapeos de forma tipada y eficiente en tiempo de compilación. Esto evita escribir código repetitivo de conversión manual, mejora la mantenibilidad y reduce errores al mapear objetos complejos.
* Se utilizó jQuery y AJAX para cumplir el requerimiento de peticiones asíncronas sin recargar la página.
---

## 🏗️ Arquitectura

![Arquitectura](docs/diagrama-arquitectura.png)

---

## 🗄️ Base de datos

Se utilizó PostgreSQL con las siguientes tablas:
* `cliente`
* `consignatario`

Además, se implementaron Stored Procedures para todas las operaciones requeridas:

| Stored Procedure          | Descripción                          |
| ------------------------- | ------------------------------------ |
| `sp_get_clientes`         | Obtiene los últimos 5 clientes       |
| `sp_add_cliente`          | Inserta un cliente                   |
| `sp_update_cliente`       | Actualiza un cliente                 |
| `sp_get_consignatarios`   | Obtiene los últimos 5 consignatarios |
| `sp_add_consignatario`    | Inserta un consignatario             |
| `sp_update_consignatario` | Actualiza un consignatario           |

---

## 📌 Comentario final

Para esta prueba se respetó el stack solicitado por el requerimiento. Sin embargo, como evolución futura, podría proponerse una arquitectura desacoplada:

* Backend: Spring Boot como API REST
* Frontend: Next.js consumiendo la API
* Base de datos: PostgreSQL

Esto permitiría escalar frontend y backend de manera independiente.

¡Gracias por leer!
