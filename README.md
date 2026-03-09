# Reto Técnico - Backend de Microservicios (Cuentas y Clientes)

Este proyecto (reto técnico) implementa dos microservicios (`Clientes` y `Cuentas`) basados en Spring Boot 4+ y Java 21, aplicando principios de diseño y comunicación asincrónica a través de RabbitMQ. El almacenamiento de datos se maneja mediante PostgreSQL.

## 🛠️ Tecnologías Utilizadas
- **Java 21**
- **Spring Boot** 4.0.3 (Web, Data JPA, Validation, AMQP)
- **PostgreSQL 15**
- **RabbitMQ** (Mensajería Asíncrona)
- **Docker & Docker Compose**
- **JUnit 5 / Mockito** (Pruebas Unitarias e Integración)

---

## 🚀 Requisitos Previos
Para levantar y ejecutar este proyecto necesitas:
- **Java JDK 21** instalado.
- **Maven** (O se puede usar el wrapper del sistema o de tu IDE).
- **Docker y Docker Compose** instalados en tu sistema.

---

## 💾 Esquema de Base de Datos y DDL
Tal como se solicita en el requerimiento, el archivo `init-multiple-databases.sql` (equivalente a `BaseDatos.sql`) contiene los scripts de creación principal de las bases de datos aisladas (`db_clientes` y `db_cuentas`). 

**Nota sobre la creación de tablas:**
En alineación con las mejores prácticas de Spring Boot y JPA/Hibernate, las sentencias manuales `CREATE TABLE` no se incluyen estáticamente en un script. En su lugar, el proyecto utiliza la propiedad `spring.jpa.hibernate.ddl-auto=update`, permitiendo que el framework genere, valide y actualice automáticamente la estructura de las tablas, relaciones y restricciones (Constraints) en tiempo de ejecución al levantar los contenedores, garantizando sincronía total con las Entidades de dominio.

---

## 📦 Instrucciones de Despliegue

### 1. Compilación de los Microservicios
Antes de levantar los contenedores, debes generar los archivos `.jar` ejecutables de cada microservicio. Puedes compilar usando tu IDE, o desde la terminal utilizando el Maven Wrapper (`mvnw`) incluido en cada microservicio:

**En Windows (PowerShell / CMD):**
```powershell
# 1. Compilar microservicio Clientes
cd microservicio-clientes
.\mvnw.cmd clean package -DskipTests

# 2. Compilar microservicio Cuentas
cd ..\microservicio-cuentas
.\mvnw.cmd clean package -DskipTests
cd ..
```

**En Linux / macOS:**
```bash
# 1. Compilar microservicio Clientes
cd microservicio-clientes
./mvnw clean package -DskipTests

# 2. Compilar microservicio Cuentas
cd ../microservicio-cuentas
./mvnw clean package -DskipTests
cd ..
```
*(Asegúrate de que las carpetas `target/` de los microservicios Clientes y Cuentas contengan su respectivo archivo `.jar`).*

### 2. Levantar la Infraestructura con Docker Compose
Una vez generados los compilados, levanta toda la infraestructura (Bases de datos, RabbitMQ y los 2 microservicios) con un solo comando en la raíz del proyecto:

```bash
docker-compose up --build
```
*(Agrega `-d` al final si deseas ejecutarlo en segundo plano).*

**¿Qué levanta este comando?**
1. **PostgreSQL (`reto-tecnico-postgres`)** en el puerto `5435`. Script inicial crea `db_clientes` y `db_cuentas`.
2. **RabbitMQ (`rabbitmq-broker`)** en el puerto `5672` (Management UI en `15672`).
3. **Microservicio Clientes (`microservicio-clientes-app`)** en el puerto `8081`.
4. **Microservicio Cuentas (`microservicio-cuentas-app`)** en el puerto `8082`.

Para detener todos los servicios de forma limpia:
```bash
docker-compose down
```

**Nota importante sobre los datos (Volúmenes):**
Si realizas cambios estructurales en la base de datos (por ejemplo, actualizas el archivo `BaseDatos.sql`) y necesitas que la base de datos se reinicie desde cero borrando los datos antiguos, debes ejecutar el comando de "bajar" añadiendo la bandera `-v` (volumes):
```bash
docker-compose down -v
```
*(Esto purgará los discos duros virtuales y ejecutará los scripts SQL como si fuera la primera vez).*

---

## 🧪 Pruebas Disponibles
El proyecto incluye coberura de pruebas según los requerimientos:
- **Prueba Unitaria (F5):** `ClienteServiceImplTest` valida la creación y la emisión de eventos a RabbitMQ.
- **Prueba de Integración (F6 - Deseable):** `MovimientoControllerIntegrationTest` valida flujos HTTP completos para control de saldos y excepciones personalizadas (`SaldoNoDisponibleException`).

## 📑 Postman Collection
Las pruebas manuales de todos los endpoints se pueden realizar con la colección JSON ubicada en la raíz del proyecto:
`Reto Tecnico Java SpringBoot - Danny Vinueza.postman_collection.postman_collection.json`
