# API de Gestión de Franquicias

Servicio REST desarrollado en **Java 21** y **Spring Boot 4.2.1** bajo **arquitectura hexagonal** para administrar franquicias, sucursales, catálogo de productos e inventario por sucursal sobre **MySQL 8 en AWS RDS** con migraciones versionadas mediante **Flyway**.

---

## Tabla de contenidos

1. [Arquitectura y tecnologías](#arquitectura-y-tecnologías)
2. [Estructura del proyecto](#estructura-del-proyecto)
3. [Paso previo: Base de datos MySQL en AWS RDS](#paso-previo-base-de-datos-mysql-en-aws-rds)
4. [Cómo levantar el proyecto con Docker](#cómo-levantar-el-proyecto-con-docker)
5. [Documentación interactiva (Swagger)](#documentación-interactiva-swagger)
6. [Estructura de la base de datos](#estructura-de-la-base-de-datos)
7. [Endpoints y ejemplos de uso](#endpoints-y-ejemplos-de-uso)

---

## Arquitectura y tecnologías

El proyecto separa la lógica de negocio de los detalles técnicos (web, base de datos y frameworks) en tres capas:

* **Dominio (`domain`):** modelos inmutables (`record`), excepciones de negocio y puertos de entrada/salida (`in` / `out`) en Java puro.
* **Aplicación (`application`):** casos de uso que orquestan las reglas de negocio (`FranquiciaService`, `SucursalService`, `ProductoService`).
* **Infraestructura (`infrastructure`):** adaptadores REST (`@RestController`), manejo global de errores, configuración de beans, OpenAPI/Swagger y persistencia con Spring Data JPA + MySQL.

**Stack técnico:** Java 21 · Spring Boot 4.2.1 · Gradle · MySQL 8.0 (AWS RDS) · Flyway · Lombok · Springdoc OpenAPI · Docker & Docker Compose · Terraform.

---

## Estructura del proyecto

```text
apifranquicias/
├── .env.example
├── .gitignore
├── .dockerignore
├── build.gradle
├── Dockerfile
├── docker-compose.yml
├── README.md
├── terraform/
│   ├── providers.tf
│   ├── variables.tf
│   ├── main.tf
│   ├── outputs.tf
│   └── terraform.tfvars.example
└── src/main/
    ├── java/com/epam/apifranquicias/
    │   ├── FranquiciasApplication.java
    │   ├── domain/
    │   │   ├── model/
    │   │   ├── exception/
    │   │   └── port/
    │   │       ├── in/
    │   │       └── out/
    │   ├── application/
    │   │   └── service/
    │   └── infrastructure/
    │       └── adapter/
    │           ├── config/
    │           ├── in/web/
    │           └── out/persistence/
    └── resources/
        ├── application.yml
        └── db/migration/
            └── V1__crear_tablas_franquicias.sql
```

---

## Paso previo: Base de datos MySQL en AWS RDS

Antes de levantar el contenedor de la aplicación con Docker, debes contar con una instancia **MySQL 8.0** activa en **AWS RDS**. Puedes crearla mediante **Terraform** (recomendado) o manualmente desde la consola de AWS.

### Opción A: Aprovisionar con Terraform (Infraestructura como Código)

1. **Prerrequisitos:** tener [AWS CLI](https://amazon.com) configurado (`aws configure`) y [Terraform](https://terraform.io) `>= 1.6.0` instalado.
2. **Configurar variables:** dentro de `terraform/`, crea `terraform.tfvars` a partir de la plantilla:
   ```bash
   cd terraform
   cp terraform.tfvars.example terraform.tfvars
   ```
   Edita `terraform.tfvars` indicando `db_password` (mínimo 8 caracteres) y `allowed_cidr` (tu IP pública en formato `X.X.X.X/32` para habilitar acceso al puerto `3306`).
3. **Crear la instancia RDS:**
   ```bash
   terraform init
   terraform plan
   terraform apply
   ```
4. **Obtener el endpoint:** al finalizar (tarda entre 3 y 5 minutos), copia el valor de `rds_endpoint`:
   ```bash
   terraform output
   ```

*(Cuando finalices tus pruebas y desees eliminar los recursos en AWS para evitar cargos, ejecuta `terraform destroy` dentro de `terraform/`).*

### Opción B: Crear la base de datos manualmente en la consola de AWS

1. Ingresa a **AWS Console → Aurora y RDS → Bases de datos → Crear base de datos**.
2. Selecciona **Configuración completa** (*Standard create*), motor **MySQL** (no *Amazon Aurora*), plantilla **Entorno de Pruebas** (*Sandbox* / *Free tier*) y versión **MySQL 8.4** (para mantener soporte estándar sin cargos extra de soporte extendido).
3. En **Configuración** y **Credenciales**, define el identificador de la instancia (por ejemplo, `franquicias-mysql`), el usuario maestro (`admin`), selecciona gestión de credenciales **Autoadministrado** (*Self managed*) y asigna una contraseña segura.
4. En **Configuración de la instancia** y **Almacenamiento**, selecciona una clase ampliable **`db.t3.micro`** o **`db.t4g.micro`**, asigna **20 GiB** (`gp2`/`gp3`) y desmarca **Habilitar escalado automático de almacenamiento**.
5. En **Conectividad**:
   * Marca **No conectar a un recurso de computación EC2** y deja la **VPC** y el **Grupo de subredes** predeterminados (zona de disponibilidad: *Sin preferencias*).
   * Habilita **Acceso público: Sí** (*Public access: Yes*).
   * Crea un **Grupo de seguridad de VPC** nuevo sin usar el prefijo `sg-` al inicio (por ejemplo, `franquicias-mysql-sg`) y verifica que tenga una regla de entrada (`Inbound rule`) para **MySQL/Aurora (puerto 3306)** desde tu dirección IP.
6. En **Autenticación de base de datos**, elige **Autenticación con contraseña** (*Password authentication*).
7. Despliega **Configuración adicional**, indica el nombre inicial de la base de datos (`DBFranquicias`), deja el cifrado predeterminado (`aws/rds`) y la actualización automática de versiones secundarias activada, y pulsa **Crear base de datos**.
8. Una vez el estado sea **Disponible** (*Available*), entra a la instancia y copia el **Endpoint** generado en la pestaña *Conectividad y seguridad* (*Connectivity & security*).


---

## Cómo levantar el proyecto con Docker

### Prerrequisitos

* [Docker Desktop](https://docker.com) instalado y en ejecución (con Docker Compose v2).
* Git para clonar el repositorio.
* La instancia **MySQL 8.0 en AWS RDS** creada y accesible desde tu red.

### Paso 1: Clonar el repositorio

```bash
git clone <URL_DEL_REPOSITORIO>
cd apifranquicias
```

### Paso 2: Configurar las variables de entorno (`.env`)

El repositorio incluye una plantilla `.env.example` sin credenciales sensibles. Crea tu archivo `.env` local a partir de ella:

* **En Windows (PowerShell):**
  ```powershell
  Copy-Item .env.example .env
  ```
* **En Windows (CMD):**
  ```cmd
  copy .env.example .env
  ```
* **En Linux / macOS / Git Bash:**
  ```bash
  cp .env.example .env
  ```

Abre el archivo `.env` recién creado y completa los datos de conexión de tu instancia en AWS RDS (`DB_HOST` con el endpoint de RDS, `DB_PORT=3306`, `DB_NAME`, `DB_USER` y `DB_PASSWORD`). El archivo `.env` está incluido en `.gitignore` para evitar subir credenciales al repositorio.

### Paso 3: Construir y levantar el contenedor

Ejecuta el siguiente comando en la raíz del proyecto:

```bash
docker compose up --build -d
```

Este comando compila el `.jar` con Gradle y arranca el contenedor `api-franquicias`, conectándose a AWS RDS y ejecutando automáticamente la migración de Flyway (`V1__crear_tablas_franquicias.sql`) para crear las tablas.

### Paso 4: Verificar el estado y los logs

```bash
docker compose ps
docker compose logs -f api-franquicias
```

Cuando veas el mensaje `Started FranquiciasApplication`, la API estará lista en `http://localhost:8080`.

### Comandos útiles de Docker

* **Detener el contenedor:**
  ```bash
  docker compose down
  ```
* **Reconstruir la imagen tras cambios en el código:**
  ```bash
  docker compose up --build -d
  ```

---

## Documentación interactiva (Swagger)

Con la aplicación en ejecución, puedes explorar y probar todos los endpoints desde el navegador:

* **Swagger UI:** `http://localhost:8080/swagger-ui.html`
* **Especificación OpenAPI (JSON):** `http://localhost:8080/v3/api-docs`

---

## Estructura de la base de datos

El esquema es gestionado por Flyway en `src/main/resources/db/migration/V1__crear_tablas_franquicias.sql` y consta de 4 tablas con motor `InnoDB` y marcas de tiempo automáticas (`DATETIME(6)`):

| Tabla | Descripción | Columnas principales |
| :--- | :--- | :--- |
| **`franquicias`** | Catálogo de franquicias registradas. | `franquicia_id` (PK), `nombre`, `fecha_creacion`, `fecha_actualizacion` |
| **`sucursales`** | Sucursales asociadas a una franquicia (`1:N`). | `sucursal_id` (PK), `franquicia_id` (FK), `nombre`, `fecha_creacion`, `fecha_actualizacion` |
| **`productos`** | Catálogo maestro de productos. | `producto_id` (PK), `nombre`, `fecha_creacion`, `fecha_actualizacion` |
| **`sucursales_productos`** | Relación entre sucursales y productos con su inventario (`N:M`). | `sucursal_producto_id` (PK), `sucursal_id` (FK), `producto_id` (FK), `stock`, `fecha_creacion`, `fecha_actualizacion` |

* **Integridad referencial:** todas las claves foráneas usan `ON DELETE RESTRICT` y `ON UPDATE CASCADE`. Al eliminar un producto de una sucursal se elimina únicamente el registro en `sucursales_productos`, conservando el producto maestro en `productos`.

---

## Endpoints y ejemplos de uso

Ruta base: `http://localhost:8080/api/v1`

### 1. Crear franquicia
* **Endpoint:** `POST /api/v1/franquicias`
* **Body (JSON):**
  ```json
  {
    "nombre": "Café del Tolima"
  }
  ```
* **Respuesta (`201 Created`):** objeto `Franquicia` creado con su `franquiciaId`.

### 2. Agregar sucursal a una franquicia
* **Endpoint:** `POST /api/v1/franquicias/{franquiciaId}/sucursales`
* **Parámetro de ruta:** `franquiciaId` (ID de la franquicia existente).
* **Body (JSON):**
  ```json
  {
    "nombre": "Sede Centro Ibagué"
  }
  ```
* **Respuesta (`201 Created`):** objeto `Sucursal` creado con su `sucursalId`.

### 3. Agregar producto a una sucursal
Permite crear un producto nuevo y asociarlo en el mismo paso (enviando `nombre`), o asociar un producto ya existente en el catálogo (enviando `productoId`):
* **Endpoint:** `POST /api/v1/sucursales/{sucursalId}/productos`
* **Parámetro de ruta:** `sucursalId` (ID de la sucursal).
* **Body (JSON - creando producto nuevo):**
  ```json
  {
    "nombre": "Café Especial 500g",
    "stock": 45
  }
  ```
* **Body (JSON - asociando producto existente):**
  ```json
  {
    "productoId": 1,
    "stock": 90
  }
  ```
* **Respuesta (`201 Created`):** objeto `SucursalProducto` con la relación y el stock inicial.

### 4. Eliminar producto de una sucursal
* **Endpoint:** `DELETE /api/v1/sucursales/{sucursalId}/productos/{productoId}`
* **Parámetros de ruta:** `sucursalId` y `productoId`.
* **Respuesta (`204 No Content`):** sin cuerpo de respuesta.

### 5. Modificar stock de un producto en una sucursal
* **Endpoint:** `PATCH /api/v1/sucursales/{sucursalId}/productos/{productoId}/stock`
* **Parámetros de ruta:** `sucursalId` y `productoId`.
* **Body (JSON):**
  ```json
  {
    "stock": 120
  }
  ```
* **Respuesta (`200 OK`):** objeto `SucursalProducto` con el stock actualizado.

### 6. Consultar producto con más stock por sucursal de una franquicia
* **Endpoint:** `GET /api/v1/franquicias/{franquiciaId}/productos-mayor-stock`
* **Parámetro de ruta:** `franquiciaId`.
* **Respuesta (`200 OK`):**
  ```json
  [
    {
      "sucursalId": 1,
      "sucursalNombre": "Sede Centro Ibagué",
      "productoId": 1,
      "productoNombre": "Café Especial 500g",
      "stock": 120
    }
  ]
  ```

### 7. Actualizar nombre de una franquicia
* **Endpoint:** `PATCH /api/v1/franquicias/{franquiciaId}/nombre`
* **Body (JSON):**
  ```json
  {
    "nombre": "Café del Tolima Gourmet"
  }
  ```
* **Respuesta (`200 OK`):** objeto `Franquicia` actualizado.

### 8. Actualizar nombre de una sucursal
* **Endpoint:** `PATCH /api/v1/sucursales/{sucursalId}/nombre`
* **Body (JSON):**
  ```json
  {
    "nombre": "Sede Principal Carrera 3"
  }
  ```
* **Respuesta (`200 OK`):** objeto `Sucursal` actualizado.

### 9. Actualizar nombre de un producto
* **Endpoint:** `PATCH /api/v1/productos/{productoId}/nombre`
* **Body (JSON):**
  ```json
  {
    "nombre": "Café Reserva Origen 500g"
  }
  ```
* **Respuesta (`200 OK`):** objeto `Producto` actualizado.

---

## Códigos de respuesta HTTP

| Código | Significado | Cuándo ocurre |
| :--- | :--- | :--- |
| **`200 OK`** | Éxito | Consultas y actualizaciones (`GET`, `PATCH`). |
| **`201 Created`** | Recurso creado | Creación de franquicia, sucursal o asignación de producto (`POST`). |
| **`204 No Content`** | Eliminado | Desvinculación exitosa de un producto en una sucursal (`DELETE`). |
| **`400 Bad Request`** | Solicitud inválida | Campos obligatorios vacíos, longitud mayor a 120 caracteres, stock negativo o producto duplicado en la misma sucursal. |
| **`404 Not Found`** | No encontrado | El ID de franquicia, sucursal, producto o relación no existe. |

## Diagrama de Arquitectura

```mermaid
flowchart LR
    Cliente["Cliente REST / Postman / Swagger UI"]

    subgraph Docker["Contenedor Docker: api-franquicias (Spring Boot 4.2.1 / Java 21)"]
        direction LR
        subgraph InfraIn["Infraestructura - Adaptadores de Entrada"]
            Controllers["FranquiciaController<br/>SucursalController<br/>ProductoController"]
            ExceptionHandler["GlobalExceptionHandler"]
        end

        subgraph App["Capa de Aplicación"]
            Services["FranquiciaService<br/>SucursalService<br/>ProductoService"]
        end

        subgraph Domain["Núcleo de Dominio (Java Puro)"]
            PortsIn["Puertos de Entrada<br/>(UseCase)"]
            Models["Modelos (Records)<br/>& Excepciones"]
            PortsOut["Puertos de Salida<br/>(RepositoryPort)"]
        end

        subgraph InfraOut["Infraestructura - Adaptadores de Salida"]
            Adapters["Persistence Adapters<br/>(JPA + Spring Data)"]
            Flyway["Flyway Migrations"]
        end
    end

    subgraph AWS["AWS Cloud"]
        RDS[("AWS RDS<br/>MySQL 8.0")]
    end

    Cliente -->|HTTP / JSON| Controllers
    Controllers --> PortsIn
    Services -.->|implementa| PortsIn
    Services --> Models
    Services --> PortsOut
    Adapters -.->|implementa| PortsOut
    Adapters -->|JDBC / SQL| RDS
    Flyway -->|V1__crear_tablas.sql| RDS
```

