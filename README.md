# 🚀 Phenomena API

Phenomena es un microservicio de backend desarrollado bajo un enfoque de arquitectura segura y escalable. Su propósito principal es gestionar la autenticación de usuarios y el control de acceso a recursos privados, implementando estándares industriales para la protección de datos.

## 🎯 ¿Qué hace este proyecto?
Este microservicio actúa como un componente central de seguridad, encargado de:
* **Gestión de Identidades:** Registro y autenticación de usuarios mediante credenciales seguras.
* **Autenticación sin estado (Stateless):** Implementación de **JWT (JSON Web Tokens)** para permitir la comunicación segura entre cliente y servidor sin necesidad de sesiones en memoria.
* **Seguridad de Datos:** Aplicación de **BCrypt** para el hashing de contraseñas, garantizando que ninguna credencial sea almacenada o expuesta en texto plano.
* **Control de Acceso:** Uso de filtros de seguridad (`JwtAuthenticationFilter`) que interceptan y validan cada petición, asegurando que solo usuarios autorizados accedan a los endpoints protegidos.

🛡️ Mantenimiento y Seguridad con Dependabot

La integridad de este proyecto es prioridad. Hemos integrado GitHub Dependabot para:

    Monitoreo Automático: Rastreo constante de todas las dependencias del pom.xml.

    Alertas de Vulnerabilidad: Recepción inmediata de notificaciones si alguna librería detecta fallos de seguridad.

    Actualización Proactiva: Generación de Pull Requests automáticos para mantener el proyecto siempre actualizado con las versiones más recientes y seguras de Spring Boot y otras librerías.


## 🛠️ Stack Tecnológico
* **Core:** Java 21, Spring Boot 4.0.6.
* **Seguridad:** Spring Security, JWT (JSON Web Tokens), BCryptPasswordEncoder.
* **Base de Datos:** H2 Database (En memoria para desarrollo ágil).
* **Herramientas:** Maven (Gestor de dependencias), Lombok.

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

phenomena/
├── src/main/java/com/tipic/phenomena/
│   ├── config/        # Configuración global de SecurityFilterChain
│   ├── controller/    # Endpoints expuestos (Auth y API)
│   ├── model/         # Modelos de entidad (User, Role)
│   ├── repository/    # Acceso a datos (JPA/H2)
│   ├── security/      # Lógica de JWT (Filter, JwtService)
│   └── service/       # Lógica de negocio y manejo de usuarios

