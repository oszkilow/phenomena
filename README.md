# 🚀 Phenomena API

Phenomena es un microservicio de backend desarrollado bajo un enfoque de arquitectura segura y escalable. Su propósito principal es gestionar la autenticación de usuarios y el control de acceso a recursos privados, implementando estándares industriales para la protección de datos.

## 🎯 ¿Qué hace este proyecto?
Este microservicio actúa como un componente central de seguridad, encargado de:
* **Gestión de Identidades:** Registro y autenticación de usuarios mediante credenciales seguras.
* **Autenticación sin estado (Stateless):** Implementación de **JWT (JSON Web Tokens)**.
* **Seguridad de Datos:** Aplicación de **BCrypt** para el hashing de contraseñas.
* **Control de Acceso:** Uso de filtros de seguridad (`JwtAuthenticationFilter`).

## 🏗️ Flujo de Autenticación
```mermaid
sequenceDiagram
    participant U as Usuario
    participant API as Phenomena API
    participant BD as Base de Datos
    U->>API: 1. Login (User/Pass)
    API->>BD: 2. Validar credenciales (BCrypt)
    BD-->>API: 3. Datos correctos
    API-->>U: 4. Generar Token JWT
    U->>API: 5. Petición protegida (Bearer Token)
    API-->>U: 6. Recurso Concedido (200 OK)


🛡️ Mantenimiento y Seguridad con Dependabot

La integridad de este proyecto es prioridad. Hemos integrado GitHub Dependabot para:

    Monitoreo Automático: Rastreo constante de todas las dependencias del pom.xml.

    Alertas de Vulnerabilidad: Recepción inmediata de notificaciones de fallos.

    Actualización Proactiva: Generación de Pull Requests automáticos.

🛠️ Stack Tecnológico

    Core: Java 21, Spring Boot 4.0.6.

    Seguridad: Spring Security, JWT, BCryptPasswordEncoder.

    Base de Datos: H2 Database.

    Herramientas: Maven, Lombok.
