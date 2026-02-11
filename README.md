# Sistema de Gestión de Recursos Empresariales (Clientes, Empleados y Proyectos)

Este repositorio contiene el código fuente de una aplicación web completa desarrollada bajo la arquitectura MVC (Modelo-Vista-Controlador) utilizando el ecosistema **Spring Boot**. El proyecto implementa una solución integral para la administración de recursos corporativos, abordando la gestión de carteras de clientes, la administración de personal y la asignación de proyectos (trabajos).

El objetivo técnico principal de este desarrollo ha sido la implementación robusta de la persistencia de datos relacionales complejos, asegurando la integridad referencial y la correcta gestión de transacciones en un entorno concurrente.

## Stack Tecnológico

La aplicación ha sido construida utilizando estándares modernos de desarrollo en Java, priorizando la mantenibilidad y la escalabilidad del código:

* **Lenguaje:** Java (JDK 17+).
* **Framework Backend:** Spring Boot 3.x.
* **Motor de Base de Datos:** MySQL.
* **ORM (Mapeo Objeto-Relacional):** Spring Data JPA / Hibernate.
* **Motor de Plantillas (Frontend):** Thymeleaf (Server-Side Rendering).
* **Diseño e Interfaz:** CSS3 nativo (Diseño personalizado sin dependencias de frameworks externos).
* **Gestión de Dependencias:** Maven.

## Arquitectura del Sistema y Decisiones de Diseño

El proyecto sigue una arquitectura en capas claramente diferenciadas para desacoplar la lógica de negocio de la infraestructura y la presentación.

### 1. Modelo de Datos y Relaciones (Entities)
Se ha diseñado un esquema de base de datos relacional normalizado, mapeado mediante anotaciones JPA (`jakarta.persistence.*`). Los desafíos técnicos resueltos incluyen:

* **Relación Muchos a Muchos (N:M):** Implementada entre las entidades `Empleado` y `Trabajo`. Se utiliza una tabla intermedia (`TrabajoEmpleados`) gestionada automáticamente por Hibernate mediante colecciones de tipo `Set` para evitar duplicidad de asignaciones y optimizar el rendimiento.
* **Relación Uno a Muchos (1:N):** Implementada entre `Cliente` y `Trabajo`. Se ha configurado la propagación de operaciones (Cascada) de tipo `PERSIST`, `MERGE` y `REMOVE`, garantizando que la eliminación de un cliente gestione correctamente la desvinculación o borrado de sus proyectos asociados.
* **Validación de Entidades:** Implementación de restricciones a nivel de esquema, como la unicidad del DNI (`unique = true`) y restricciones de nulidad para asegurar la consistencia de los datos almacenados.

### 2. Capa de Acceso a Datos (Repositories)
La capa de persistencia extiende de `JpaRepository` pero va más allá de las operaciones CRUD básicas. Se han implementado estrategias de consulta avanzadas para cubrir requisitos de negocio específicos:

* **Consultas Nativas (SQL):** Uso de la anotación `@Query(nativeQuery = true)` para operaciones de alto rendimiento y filtrado específico (ej. filtrar empleados por rango salarial o clientes por sexo).
* **JPQL (Java Persistence Query Language):** Consultas orientadas a objetos para búsquedas semánticas (ej. búsqueda por coincidencia de nombre y apellidos).
* **Gestión Transaccional:** Uso explícito de las anotaciones `@Transactional` y `@Modifying` en los repositorios para asegurar la atomicidad en operaciones de actualización (`UPDATE`) y borrado (`DELETE`), previniendo estados inconsistentes en la base de datos.

### 3. Capa de Controladores (Controllers)
Los controladores RESTful (`@Controller`) gestionan el flujo de la aplicación y la inyección de dependencias de los repositorios. Se ha estructurado un controlador por entidad (`ClienteController`, `EmpleadoController`, `TrabajoController`) y un `MenuController` para la orquestación de la navegación principal.

### 4. Interfaz de Usuario (Frontend)
La interfaz se ha desarrollado utilizando Thymeleaf para la renderización dinámica de HTML. A diferencia de las soluciones estándar basadas en Bootstrap, se ha implementado un sistema de diseño propio mediante CSS modular (`formularios.css`, `listado.css`, `aspecto_menus.css`).

Se ha aplicado una **Teoría de Color Funcional** para mejorar la Experiencia de Usuario (UX):
* **Tonos Verdes:** Acciones de creación y confirmación.
* **Tonos Azules:** Operaciones de edición y modificación.
* **Tonos Rojos/Salmón:** Operaciones críticas de eliminación.
* **Tonos Violetas:** Navegación y retorno.

## Instrucciones de Instalación y Despliegue

Para ejecutar este proyecto en un entorno local, debe cumplir con los requisitos previos y seguir los pasos detallados:

### Requisitos Previos
* Java Development Kit (JDK) 17 o superior.
* Servidor MySQL (local o remoto).
* Maven (o utilizar el wrapper incluido `mvnw`).

### Configuración de la Base de Datos
La aplicación espera una base de datos llamada `empresa`. La configuración de conexión se encuentra en el archivo `src/main/resources/application.properties`.

1.  Cree el esquema en su servidor MySQL:
    ```sql
    CREATE DATABASE empresa;
    ```
2.  Verifique o actualice las credenciales en `application.properties`:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/empresa
    spring.datasource.username=root
    spring.datasource.password=SU_CONTRASEÑA
    spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
    ```
    *Nota: La propiedad `spring.jpa.hibernate.ddl-auto=update` está activa, por lo que las tablas se crearán automáticamente al iniciar la aplicación.*

### Compilación y Ejecución
Debe abrir una terminal en la raíz del proyecto y ejecutar:

```bash
# En Windows
mvnw.cmd spring-boot:run

# En Linux/Mac
./mvnw spring-boot:run
```
Una vez iniciada la aplicación, acceda a través de su navegador web en la dirección: `http://localhost:8080/`.

## Funcionalidades Detalladas

* **Gestión de Clientes:** Implementación de operaciones para el alta, baja y modificación de registros, incluyendo la validación de campos específicos como la fecha de nacimiento y el estado civil.
* **Gestión de Empleados:** Administración de datos del personal con control de nómina (sueldos), validación de unicidad de documentos de identidad (DNI) y gestión de perfiles individuales.
* **Gestión de Proyectos (Trabajos):** Módulo para la creación de trabajos vinculados obligatoriamente a un cliente, con capacidad de asignación dinámica de empleados mediante relaciones muchos a muchos.
* **Búsqueda y Filtrado:** Generación de listados dinámicos que se actualizan en tiempo real tras cada operación de persistencia, garantizando la visibilidad inmediata de los cambios en la base de datos.

## Estructura del Proyecto

En esta sección se detalla la organización de los archivos y directorios que componen la solución, siguiendo las convenciones de un proyecto Maven y Spring Boot:

```text
practica4/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/tema5/practica4/
│   │   │       ├── Practica4Application.java      # Clase principal de Spring Boot
│   │   │       ├── controller/                    # Controladores de la capa web
│   │   │       │   ├── ClienteController.java
│   │   │       │   ├── EmpleadoController.java
│   │   │       │   ├── MenuController.java
│   │   │       │   └── TrabajoController.java
│   │   │       ├── entity/                        # Entidades JPA (Modelos)
│   │   │       │   ├── Cliente.java
│   │   │       │   ├── Empleado.java
│   │   │       │   └── Trabajo.java
│   │   │       └── repository/                    # Interfaces de acceso a datos
│   │   │           ├── IClienteRepository.java
│   │   │           ├── IEmpleadoRepository.java
│   │   │           └── ITrabajoRepository.java
│   │   └── resources/
│   │       ├── application.properties             # Configuración del sistema y DB
│   │       ├── static/
│   │       │   └── css/                           # Hojas de estilo modulares
│   │       │       ├── aspecto_menus.css
│   │       │       ├── borrar.css
│   │       │       ├── formularios.css
│   │       │       └── listado.css
│   │       └── templates/                         # Vistas dinámicas (Thymeleaf)
│   │           ├── indice.html
│   │           ├── clientes/
│   │           │   ├── borrar.html
│   │           │   ├── formularios.html
│   │           │   ├── listado.html
│   │           │   └── menu.html
│   │           ├── empleados/
│   │           │   ├── borrar.html
│   │           │   ├── formularios.html
│   │           │   ├── listado.html
│   │           │   └── menu.html
│   │           └── trabajos/
│   │               ├── borrar.html
│   │               ├── formularios.html
│   │               ├── listado.html
│   │               └── menu.html
├── pom.xml                                        # Gestión de dependencias Maven
└── README.md
```