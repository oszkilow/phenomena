# 🚀 Phenomena API

[![Java](https://img.shields.io/badge/Java-21-blue.svg)]()
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.6-brightgreen.svg)]()
[![Security](https://img.shields.io/badge/Security-JWT_&_BCrypt-red.svg)]()

Phenomena es un microservicio diseñado para la gestión segura de identidades y control de acceso. Implementa arquitectura **Stateless** para garantizar la escalabilidad y seguridad de los datos.

---

## 🛠️ Stack Tecnológico
| Categoría | Herramienta |
| :--- | :--- |
| **Framework** | Spring Boot 4.0.6 |
| **Lenguaje** | Java 21 |
| **Seguridad** | JWT, Spring Security, BCrypt |
| **Base de Datos** | H2 (In-Memory) |
| **Gestión** | Maven |

---

## 🏗️ Arquitectura y Componentes
El proyecto sigue una arquitectura por capas bien definida para facilitar el mantenimiento y la escalabilidad:

* **`config/`**: Configuración centralizada de `SecurityFilterChain` y políticas de acceso.
* **`controller/`**: Exposición de endpoints REST para Auth y Dashboard.
* **`model/`**: Definición de entidades de usuario y roles.
* **`repository/`**: Capa de persistencia y acceso a datos.
* **`security/`**: Núcleo de autenticación (Filtros JWT y servicios de tokenización).
* **`service/`**: Lógica de negocio y manejo de encriptación.

---

## 🛡️ Seguridad Proactiva
Este repositorio prioriza la seguridad del código mediante herramientas integradas:

1. **Dependabot:** Monitoreo automatizado del archivo `pom.xml` para detectar vulnerabilidades en dependencias antes de que sean explotables.
2. **Encriptación:** Uso de `BCryptPasswordEncoder` para asegurar que las contraseñas nunca sean legibles en la base de datos.
3. **Autenticación:** Implementación de tokens JWT para eliminar la necesidad de sesiones en servidor.

---

## 🚀 Guía de Inicio Rápido
1. **Clonar:** `git clone https://github.com/oszkilow/phenomena.git`
2. **Compilar:** `mvn clean install`
3. **Ejecutar:** `mvn spring-boot:run`
