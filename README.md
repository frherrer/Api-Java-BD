# Evaluación del módulo

## Contexto de la actividad

En la actualidad, las aplicaciones empresariales necesitan comunicarse entre sí a través de servicios estandarizados y eficientes. El uso de servicios RESTful ha tomado gran relevancia por su ligereza, escalabilidad y facilidad de integración. El Spring Framework, mediante su módulo Spring Web, facilita la construcción de APIs REST robustas que permiten la interoperabilidad entre distintos sistemas. Esta actividad busca que los estudiantes diseñen e implementen un servicio REST con Spring para resolver un problema concreto que implique la integración entre sistemas.

## Objetivo general

Desarrollar una API REST utilizando Spring Framework que permita la gestión de recursos compartidos entre distintas aplicaciones, aplicando buenas prácticas de diseño y principios de interoperabilidad.

## Descripción del reto

Tu tarea es construir una API REST con Spring Boot que funcione como sistema de catálogo de productos para un conjunto de tiendas. Este servicio será consumido por diversas aplicaciones cliente (aplicaciones móviles, dashboards web, u otros servicios) y debe cumplir con los siguientes requerimientos:

* Permitir operaciones CRUD sobre el recurso Producto.
* Cada producto debe tener: id, nombre, descripción, precio, y stockDisponible.
* Exponer endpoints REST que sigan convenciones (GET, POST, PUT, DELETE).
* Utilizar anotaciones de Spring para definir los controladores, servicios y repositorios.
* Serializar y deserializar datos en formato JSON.
* Manejar errores mediante respuestas estandarizadas.
* Incorporar control de versiones en los endpoints (/api/v1/productos).
* Implementar CORS para permitir el acceso desde otros dominios.

## Fases de desarrollo

### Fase 1: Diseño del modelo y arquitectura del servicio

* Define la clase Producto y su representación como recurso REST.
* Crea un esquema de arquitectura con capas: Controlador, Servicio y Repositorio.
* Diseña los endpoints siguiendo buenas prácticas REST y estilo plural (/productos, /productos/{id}).

### Fase 2: Implementación del servicio con Spring Boot

* Inicializa un proyecto Spring Boot con dependencias necesarias: spring-boot-starter-web, spring-boot-devtools, spring-boot-starter-data-jpa, H2 o MySQL.
* Crea el controlador REST (ProductoController) con todos los métodos necesarios.
* Implementa la lógica en la capa de servicio (ProductoService).
* Configura un repositorio que interactúe con la base de datos (ProductoRepository).
* Usa anotaciones como @RestController, @Service, @Repository, @RequestMapping, @PathVariable, @RequestBody

### Fase 3: Interoperabilidad y buenas prácticas

* Configura CORS para aceptar solicitudes desde cualquier cliente (@CrossOrigin o configuración global).
* Asegura que las respuestas tengan el formato y códigos HTTP adecuados (201 al crear, 404 si no existe, etc.).
* Documenta los endpoints usando Swagger u OpenAPI (opcional, recomendado).
* Agrega control de versiones con la convención /api/v1.

### Fase 4: Pruebas y verificación

* Verifica el funcionamiento de cada endpoint usando Postman o curl.
* Realiza pruebas de integración con otra aplicación (puede ser mock).
* Asegúrate de que el servicio permita ser consumido correctamente desde distintas aplicaciones.

# Cómo ejecutar el proyecto

## 1. Requisitos previos

* Java 21 
* Maven
* MySQL Server

## 2. Crear la base de datos

Ejecuta el script SQL incluido en:
```
db/productos_api.sql
```

## 3. Configurar application.properties

En:
```
src/main/resources/application.properties
```

Ajusta tu usuario y contraseña de MySQL:
```
spring.datasource.username=root
spring.datasource.password=tu_clave
```

## 4. Compilar y ejecutar

Con Maven:
```
mvn clean package
mvn spring-boot:run
```

La aplicación correrá en:
```
http://localhost:8080
```

## ✔ Endpoints disponibles

| Método | Endpoint               | Descripción             |
| ------ | ---------------------- | ----------------------- |
| GET    | /api/v1/productos      | Listar productos        |
| GET    | /api/v1/productos/{id} | Obtener producto por ID |
| POST   | /api/v1/productos      | Crear producto          |
| PUT    | /api/v1/productos/{id} | Actualizar producto     |
| DELETE | /api/v1/productos/{id} | Eliminar producto       |

##  Datos de prueba

El archivo SQL contiene 10 productos precargados.

## Pruebas realizadas.

### GET → http://localhost:8080/api/v1/productos

![Imagen 1](img/1.png)
![Imagen 2](img/2.png)

### POST → http://localhost:8080/api/v1/productos

![Imagen 3](img/3.png)
![Imagen 4](img/4.png)

### GET → http://localhost:8080/api/v1/productos/{id}

![Imagen 5](img/5.png)

### PUT → http://localhost:8080/api/v1/productos/{id}

![Imagen 6](img/6.png)

### DELETE → http://localhost:8080/api/v1/productos/{id}

![Imagen 7](img/7.png)
![Imagen 8](img/8.png)
![Imagen 9](img/9.png)








