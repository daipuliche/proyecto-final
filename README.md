# API de gestión de productos y pedidos

## Descripción

API REST desarrollada con **Java y Spring Boot** para gestionar un catálogo de productos, sus categorías y los pedidos realizados. La aplicación utiliza **MySQL** como sistema de gestión de base de datos y **Spring Data JPA** para la persistencia de la información.

El proyecto permite realizar operaciones CRUD sobre productos, consultar categorías, calcular el valor del inventario y registrar pedidos. Al crear un pedido se valida la disponibilidad de stock, se calcula el importe total y se descuenta del inventario la cantidad solicitada.

## Funcionalidades

- Listar todos los productos y consultar un producto por su ID.
- Registrar, modificar y eliminar productos.
- Buscar productos por nombre, sin distinguir mayúsculas y minúsculas.
- Filtrar productos por categoría.
- Consultar los productos junto con el nombre de su categoría.
- Calcular el valor total del inventario.
- Listar las categorías disponibles.
- Crear pedidos con uno o varios productos.
- Consultar todos los pedidos o uno en particular.
- Validar los datos ingresados y controlar el stock disponible.
- Devolver códigos HTTP y mensajes de error según el resultado de cada operación.

## Tecnologías y herramientas

| Tecnología / herramienta | Uso |
|---|---|
| Java 17 | Lenguaje de programación |
| Spring Boot 4.2.0 | Framework de la aplicación |
| Spring Web MVC | Desarrollo de endpoints REST |
| Spring Data JPA | Persistencia y acceso a datos |
| Hibernate | Mapeo objeto-relacional |
| MySQL | Base de datos relacional |
| Maven | Gestión de dependencias y compilación |
| Lombok | Dependencia incluida en el proyecto |
| VS Code | Entorno de desarrollo |
| REST Client | Ejecución de pruebas HTTP desde VS Code |
| JUnit 5 / Spring Boot Test | Pruebas automatizadas |

## Requisitos previos

Antes de ejecutar el proyecto es necesario tener instalado:

- JDK 17.
- MySQL Server.
- Visual Studio Code (u otro IDE compatible con proyectos Maven).
- Extensión **REST Client** de VS Code, para ejecutar las solicitudes del archivo `pruebas.http`.

## Base de datos

La aplicación utiliza una base de datos MySQL llamada `tienda`. Antes de iniciar la API, es necesario crear la base de datos y sus cuatro tablas.

### Estructura de las tablas

| Tabla | Descripción |
|---|---|
| `categoria` | Almacena las categorías de productos. |
| `producto` | Almacena los productos, su precio, stock y categoría. |
| `pedido` | Almacena la fecha y el total de cada pedido. |
| `linea_pedido` | Almacena el detalle de productos incluidos en cada pedido. |

### Relaciones entre tablas

- Una categoría puede estar asociada a varios productos.
- Cada producto pertenece a una categoría.
- Un pedido puede contener varias líneas de pedido.
- Cada línea de pedido corresponde a un producto y a un pedido.

Las relaciones se implementan mediante claves foráneas:

- `producto.categoria_id` → `categoria.id`
- `linea_pedido.pedido_id` → `pedido.id`
- `linea_pedido.producto_id` → `producto.id`

### Creación de la base de datos y las tablas

1. Iniciar MySQL Server.
2. Abrir MySQL Workbench (o una herramienta equivalente).
3. Abrir una nueva pestaña de consulta SQL.
4. Ejecutar el siguiente script completo:

```sql
CREATE DATABASE tienda;

USE tienda;

CREATE TABLE categoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    categoria_id INT NOT NULL,
    FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

CREATE TABLE pedido (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATETIME(6),
    total DECIMAL(38,2)
);

CREATE TABLE linea_pedido (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pedido_id INT,
    producto_id INT,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(38,2),
    FOREIGN KEY (pedido_id) REFERENCES pedido(id),
    FOREIGN KEY (producto_id) REFERENCES producto(id)
);
```

El script crea la base `tienda` y las tablas `categoria`, `producto`, `pedido` y `linea_pedido`.

### Carga de datos iniciales para las pruebas

La creación de las tablas no carga registros de ejemplo. Para probar las operaciones de productos y pedidos, insertar primero algunas categorías y productos:

```sql
USE tienda;

INSERT INTO categoria (nombre)
VALUES
    ('Blanco'),
    ('Tinto'),
    ('Espumoso');

INSERT INTO producto (nombre, precio, stock, categoria_id)
VALUES
    ('Chardonnay', 12000.00, 8, 1),
    ('Torrontes', 15000.00, 10, 1),
    ('Malbec', 15500.00, 7, 2),
    ('Cabernet Sauvignon', 16000.00, 17, 2)
    ('Pinot Noir', 18500.00, 16, 2);
    ('Extra Brut', 18000.00, 25, 3)
    ('Dolce', 20000.00, 14, 3)
    ('Demi Sec', 16000.00, 0, 3)

```

Los ID utilizados en las pruebas deben corresponder a los registros existentes en la base de datos. Si ya hay datos cargados, verificar los identificadores antes de ejecutar las solicitudes.

Para consultar los registros:

```sql
SELECT * FROM categoria;
SELECT * FROM producto;
SELECT * FROM pedido;
SELECT * FROM linea_pedido;
```

## Configuración de la conexión

La configuración de acceso a MySQL se encuentra en:

`src/main/resources/application.properties`

Verificar que el nombre de la base de datos, el usuario y la contraseña coincidan con la configuración local de MySQL.



## Ejecución del proyecto

Clase principal:

   `src/main/java/com/proyectofinal/api_proyectofinal/ApiProyectofinalApplication.java`


Una vez iniciada, la API queda disponible en:

`http://localhost:8080`


## Endpoints disponibles

Todas las solicitudes utilizan la dirección base `http://localhost:8080`.

### Productos

| Método | Endpoint | Descripción | Respuesta esperada |
|---|---|---|---|
| GET | `/productos` | Lista todos los productos. | 200 OK |
| GET | `/productos/{id}` | Obtiene un producto por ID. | 200 OK / 404 Not Found |
| POST | `/productos` | Registra un producto. | 201 Created |
| PUT | `/productos/{id}` | Actualiza un producto existente. | 200 OK / 404 Not Found |
| DELETE | `/productos/{id}` | Elimina un producto. | 204 No Content |
| GET | `/productos?nombre={nombre}` | Busca productos por nombre. | 200 OK |
| GET | `/productos/categoria/{categoria}` | Filtra productos por nombre de categoría. | 200 OK |
| GET | `/productos/valor-inventario` | Calcula el valor total del inventario. | 200 OK |
| GET | `/productos/con-categoria` | Lista productos con el nombre de su categoría. | 200 OK |

#### Ejemplo: crear un producto

```http
POST http://localhost:8080/productos
Content-Type: application/json

{
  "nombre": "Cabernet Franc",
  "precio": 8000,
  "stock": 6,
  "categoria": {
    "id": 1
  }
}
```

La categoría se envía como un objeto con su `id`, que debe existir previamente en la tabla `categoria`.

#### Ejemplo: actualizar un producto

```http
PUT http://localhost:8080/productos/1
Content-Type: application/json

{
  "nombre": "Cabernet",
  "precio": 22000,
  "stock": 18,
  "categoria": {
    "id": 1
  }
}
```

### Categorías

| Método | Endpoint | Descripción | Respuesta esperada |
|---|---|---|---|
| GET | `/categorias` | Lista todas las categorías. | 200 OK |

### Pedidos

| Método | Endpoint | Descripción | Respuesta esperada |
|---|---|---|---|
| POST | `/pedidos` | Crea un pedido con uno o varios productos. | 201 Created |
| GET | `/pedidos` | Lista todos los pedidos con su detalle. | 200 OK |
| GET | `/pedidos/{id}` | Obtiene un pedido por ID con su detalle. | 200 OK / 404 Not Found |

#### Ejemplo: crear un pedido

```http
POST http://localhost:8080/pedidos
Content-Type: application/json

{
  "items": [
    {
      "productoId": 1,
      "cantidad": 2
    },
    {
      "productoId": 2,
      "cantidad": 1
    }
  ]
}
```

Al registrar un pedido, la aplicación:

1. Verifica que se haya enviado al menos un producto.
2. Valida que las cantidades sean mayores a cero.
3. Comprueba que no se repita un producto dentro del mismo pedido.
4. Verifica que cada producto exista.
5. Comprueba que haya stock suficiente.
6. Calcula el total utilizando el precio de cada producto y la cantidad solicitada.
7. Guarda el pedido y sus líneas de detalle.
8. Descuenta del stock las unidades correspondientes.

El precio unitario guardado en cada línea corresponde al precio del producto al momento de crear el pedido.

## Pruebas de la API

El proyecto incluye el archivo `pruebas.http`, ubicado en la raíz de `api_proyectofinal`. Contiene solicitudes HTTP para probar los endpoints desde Visual Studio Code utilizando la extensión **REST Client**.


### Casos contemplados en `pruebas.http`

| N.º | Operación / escenario | Resultado esperado |
|---:|---|---|
| 1 | Listar productos. | 200 OK |
| 2 | Crear un producto. | 201 Created |
| 3 | Obtener un producto por ID. | 200 OK |
| 4 | Actualizar un producto. | 200 OK |
| 5 | Eliminar un producto. | 204 No Content |
| 6 | Buscar por nombre. | 200 OK |
| 7 | Buscar por nombre en mayúsculas. | 200 OK |
| 8 | Buscar por categoría. | 200 OK |
| 9 | Buscar una categoría sin productos. | 200 OK, lista vacía |
| 10 | Consultar el valor del inventario. | 200 OK |
| 11 | Listar productos con su categoría. | 200 OK |
| 12 | Crear un pedido válido. | 201 Created |
| 13 | Listar pedidos. | 200 OK |
| 14 | Obtener un pedido por ID. | 200 OK |
| 15 | Consultar un pedido inexistente. | 404 Not Found |
| 16 | Crear un pedido con stock insuficiente. | 400 Bad Request |
| 17 | Crear un pedido con un producto inexistente. | 404 Not Found |
| 18 | Crear un pedido sin productos. | 400 Bad Request |
| 19 | Intentar eliminar un producto asociado a un pedido. | 409 Conflict (previsto en el archivo de pruebas) |



### Pruebas automatizadas

El proyecto también contiene una prueba automatizada en:

`src/test/java/com/proyectofinal/api_proyectofinal/ApiProyectofinalApplicationTests.java`

La prueba `contextLoads()` verifica que el contexto de Spring Boot pueda iniciarse correctamente.

Para ejecutarla desde la terminal:

```bash
mvnw.cmd test
```

En Linux / macOS:

```bash
./mvnw test
```

Esta prueba verifica la carga del contexto de la aplicación. Los casos funcionales de los endpoints descriptos anteriormente se ejecutan manualmente mediante REST Client.

## Validaciones y manejo de errores

La clase `Validador` contiene validaciones para los datos de los productos:

- El nombre no puede estar vacío.
- El precio es obligatorio y no puede ser negativo.
- El stock no puede ser negativo.

Además, los servicios controlan otras reglas de negocio:

- No se permite registrar productos con nombres duplicados (sin distinguir mayúsculas y minúsculas).
- La categoría indicada para un producto debe existir.
- Los pedidos deben contener al menos un producto.
- Las cantidades solicitadas deben ser mayores a cero.
- No se puede repetir un producto dentro del mismo pedido.
- No se puede realizar un pedido si el stock disponible es insuficiente.

La clase `GlobalExceptionHandler`, mediante `@RestControllerAdvice`, centraliza el tratamiento de excepciones y devuelve respuestas HTTP.

| Código HTTP | Situación |
|---|---|
| 200 OK | Consulta o actualización realizada correctamente. |
| 201 Created | Producto o pedido creado correctamente. |
| 204 No Content | Producto eliminado correctamente. |
| 400 Bad Request | Datos inválidos, cantidad incorrecta, pedido vacío o stock insuficiente. |
| 404 Not Found | Producto o pedido inexistente. |
| 409 Conflict | Producto duplicado. También es el resultado previsto para conflictos de integridad al eliminar productos relacionados, sujeto al manejo específico indicado anteriormente. |


## Estructura del proyecto

```text
api_proyectofinal/
├── src/
│   ├── main/
│   │   ├── java/com/proyectofinal/api_proyectofinal/
│   │   │   ├── config/        # Configuración CORS
│   │   │   ├── controller/    # Controladores REST
│   │   │   ├── dto/           # Objetos para solicitudes y respuestas
│   │   │   ├── exception/     # Excepciones y manejo global de errores
│   │   │   ├── model/         # Entidades JPA
│   │   │   ├── repository/    # Repositorios de persistencia
│   │   │   ├── service/       # Lógica de negocio
│   │   │   ├── util/          # Validaciones
│   │   │   └── ApiProyectofinalApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/              # Pruebas automatizadas
├── pruebas.http               # Pruebas manuales de endpoints
├── pom.xml                    # Dependencias y configuración Maven
├── mvnw
└── mvnw.cmd
```



## Configuración CORS

La clase `CorsConfig` habilita solicitudes desde los siguientes orígenes:

- `http://127.0.0.1:5500`
- `http://localhost:5500`

Se permiten los métodos HTTP GET, POST, PUT y DELETE. Esta configuración permite la comunicación con un frontend ejecutado localmente en el puerto 5500.


## Autora
Daiana Puliche

---
