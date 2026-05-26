# 🚀 Phenomena API

Phenomena es un microservicio robusto y seguro desarrollado con **Spring Boot**, diseñado para gestionar autenticación de usuarios y acceso a recursos protegidos mediante **JWT (JSON Web Tokens)**.

## 🛠️ Tecnologías Utilizadas
* **Java 21**
* **Spring Boot 4.0.6**
* **Spring Security** (Protección de rutas)
* **JWT** (Autenticación sin estado)
* **BCrypt** (Hashing de contraseñas)
* **H2 Database** (Base de datos en memoria)
* **Lombok** (Reducción de código repetitivo)
* **Maven** (Gestor de dependencias)
* 
* 🛡️ Mantenimiento y Seguridad (Dependabot)
* 
Este proyecto cuenta con **GitHub Dependabot** activado. Esto significa que:
* El repositorio monitorea automáticamente las dependencias de Maven.
* Se reciben alertas inmediatas si alguna librería (Spring Boot, JWT, etc.) presenta vulnerabilidades de seguridad.
* Se generan *Pull Requests* automáticos para actualizar las versiones a las más seguras.

## ✨ Características Implementadas
- [x] **Seguridad Avanzada:** Configuración de `SecurityFilterChain`.
- [x] **Autenticación JWT:** Generación y validación de tokens.
- [x] **Hashing BCrypt:** Encriptación de contraseñas.
- [x] **Filtro Personalizado:** `JwtAuthenticationFilter` para interceptar peticiones.
- [x] **Estructura Escalable:** Código organizado por capas.

## 📋 Endpoints Principales

| Método | Endpoint | Descripción | Requiere Auth |
| :--- | :--- | :--- | :--- |
| `POST` | `/auth/login` | Obtener token de acceso | No |
| `GET` | `/api/dashboard` | Acceso a panel privado | **Sí (Bearer)** |

## 🏗️ Flujo de Autenticación

```mermaid
sequenceDiagram
    participant Usuario
    participant API
    participant BD
    Usuario->>API: 1. Login (User/Pass)
    API->>BD: 2. Verificar credenciales (BCrypt)
    BD-->>API: 3. Datos validados
    API-->>Usuario: 4. JWT Token
    Usuario->>API: 5. Petición con Token
    API-->>Usuario: 6. Recurso Protegido

phenomena/
├── src/main/java/com/tipic/phenomena/
│   ├── config/        # Configuración de Seguridad
│   ├── controller/    # Endpoints de la API
│   ├── model/         # Entidades de datos
│   ├── repository/    # Acceso a base de datos
│   ├── security/      # Lógica de JWT y Filtros
│   └── service/       # Lógica de negocio