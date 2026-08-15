# SICOGI - Módulo Backend (Spring Boot)

**Evidencia de desempeño:** GA7-220501096-AA3-EV01  
**Programa de formación:** Análisis y Desarrollo de Software (ADSO) - SENA  
**Aprendiz:** Wilmer Andrés Madroñero López  
**Proyecto:** SICOGI  

---

## 📋 Descripción del Proyecto

Este repositorio contiene la implementación del módulo backend para la gestión de módulos del sistema **SICOGI**. Desarrollado con el framework **Spring Boot**, el proyecto expone servicios y endpoints RESTful para la creación, actualización y consulta de registros de activos e inventario, cumpliendo con los estándares de arquitectura y codificación requeridos en el ciclo de desarrollo de software.

---

## 🚀 Tecnologías y Herramientas Utilizadas

- **Lenguaje de Programación:** Java 17
- **Framework Principal:** Spring Boot 3.1.5
- **Módulos Spring:** Spring Web (REST Controllers)
- **Gestor de Dependencias y Construcción:** Apache Maven
- **Persistencia / Base de Datos Integrada:** Supabase Integration / Spring Data API
- **Control de Versiones:** Git / GitHub

---

## 🛠️ Arquitectura y Estructura del Código

El proyecto fue diseñado siguiendo una arquitectura en capas desacoplada:

```text
SICOGI_Backend/
├── src/
│   └── main/
│       └── java/
│           └── com/sicogi/
│               ├── SicogiApplication.java   # Clase principal de arranque
│               ├── controller/
│               │   └── ItemController.java   # Controlador REST (endpoints GET, POST)
│               └── model/
│                   └── Item.java             # Entidad / Modelo de datos
├── pom.xml                                   # Configuración de dependencias Maven
└── README.md                                 # Documentación del módulo
```

---

## ⚙️ Endpoints de la API REST

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/v1/items` | Obtiene la lista completa de elementos registrados en el módulo SICOGI. |
| `POST` | `/api/v1/items` | Registra un nuevo elemento en el sistema mediante payload JSON. |

---

## 🚀 Instrucciones de Ejecución

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/WilmerMadronero/SICOGI-modulo-java.git
   ```
2. Abrir la terminal dentro del directorio `SICOGI_Backend`.
3. Compilar e iniciar la aplicación utilizando Maven:
   ```bash
   mvn spring-boot:run
   ```
4. Probar los endpoints expuestos en:
   `http://localhost:8080/api/v1/items`
