# Microservicio de Citas Médicas 🏥

Un microservicio REST desarrollado con **Spring Boot** para gestionar citas médicas. Este proyecto implementa una arquitectura en capas y utiliza una base de datos H2 en memoria.

## 📋 Descripción del Proyecto

Este microservicio permite gestionar citas médicas mediante una API REST. Proporciona funcionalidades para:
- Listar todas las citas médicas registradas
- Buscar una cita específica por ID
- Crear nuevas citas médicas

Cada cita contiene la siguiente información:
- **ID**: Identificador único de la cita
- **Paciente**: Nombre del paciente
- **Fecha**: Fecha de la cita (formato: YYYY-MM-DD)
- **Motivo**: Razón de la consulta médica
- **Estado**: Estado actual de la cita (Programada, Completada, Cancelada, etc.)

## 📁 Estructura de Carpetas

```
cita/
├── src/
│   ├── main/
│   │   ├── java/com/hospital/cita/
│   │   │   ├── CitaApplication.java          # Clase principal de la aplicación
│   │   │   ├── controller/
│   │   │   │   └── CitaController.java       # Controlador REST (mapea endpoints)
│   │   │   ├── entity/
│   │   │   │   └── Cita.java                 # Entidad JPA (mapeo a base de datos)
│   │   │   ├── repository/
│   │   │   │   └── CitaRepository.java       # Acceso a datos (queries)
│   │   │   ├── service/
│   │   │   │   ├── CitaService.java          # Interfaz de servicio (contrato)
│   │   │   │   └── impl/
│   │   │   │       └── CitaServiceImpl.java   # Lógica de negocio (implementación)
│   │   └── resources/
│   │       └── application.properties         # Configuración de la aplicación
│   └── test/
│       └── java/com/hospital/cita/
│           └── CitaApplicationTests.java     # Pruebas unitarias
├── pom.xml                                    # Dependencias y configuración Maven
└── README.md                                  # Este archivo
```

## 🔧 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- **Java JDK 11** o superior
- **Maven 3.6.0** o superior
- **IDE** recomendado: IntelliJ IDEA, Eclipse o VS Code

Verificar instalación:
```bash
java -version
mvn -version
```

## 🚀 Instrucciones para Correr el Proyecto

### 1. Clonar o descargar el proyecto
```bash
cd cita
```

### 2. Compilar el proyecto
```bash
mvn clean compile
```

### 3. Empaquetar el proyecto
```bash
mvn clean package
```

### 4. Ejecutar la aplicación

**Opción A - Desde Maven:**
```bash
mvn spring-boot:run
```

**Opción B - Desde el JAR compilado:**
```bash
java -jar target/cita-0.0.1-SNAPSHOT.jar
```

### 5. Verificar que el servidor está corriendo
El servidor debería estar disponible en: `http://localhost:9000`

Deberías ver un mensaje similar a:
```
Tomcat started on port(s): 9000 (http) with context path ''
```

## 📊 Endpoints de la API

| Método | Ruta | Descripción | Respuesta |
|--------|------|-------------|-----------|
| GET | `/api/citas` | Obtener todas las citas | Lista de citas (200) |
| GET | `/api/citas/{id}` | Obtener cita por ID | Cita solicitada (200) o error (404) |
| POST | `/api/citas` | Crear una nueva cita | Cita creada (201) |

### Ejemplos de Uso

#### 1. **Listar todas las citas** (GET)
**URL:** `http://localhost:9000/api/citas`

**Respuesta (200 OK):**
```json
[
  {
    "id": 1,
    "paciente": "Juan Pérez",
    "fecha": "2026-05-01",
    "motivo": "Revisión general",
    "estado": "Programada"
  },
  {
    "id": 2,
    "paciente": "María García",
    "fecha": "2026-05-02",
    "motivo": "Consulta oftalmológica",
    "estado": "Completada"
  }
]
```

#### 2. **Obtener cita por ID** (GET)
**URL:** `http://localhost:9000/api/citas/1`

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "paciente": "Juan Pérez",
  "fecha": "2026-05-01",
  "motivo": "Revisión general",
  "estado": "Programada"
}
```

**Respuesta si no existe (404 Not Found):**
```json
{
  "timestamp": "2026-04-30T00:25:03.200Z",
  "status": 404,
  "error": "Not Found",
  "path": "/api/citas/999"
}
```

#### 3. **Crear una nueva cita** (POST)
**URL:** `http://localhost:9000/api/citas`

**Body (JSON):**
```json
{
  "paciente": "Carlos López",
  "fecha": "2026-05-10",
  "motivo": "Control de tensión",
  "estado": "Programada"
}
```

**Respuesta (201 Created):**
```json
{
  "id": 3,
  "paciente": "Carlos López",
  "fecha": "2026-05-10",
  "motivo": "Control de tensión",
  "estado": "Programada"
}
```

## 🗄️ Base de Datos H2

Este proyecto utiliza **H2 Database** en memoria, lo que significa que:
- La base de datos se crea automáticamente al iniciar la aplicación
- Los datos se pierden cuando se detiene la aplicación
- Es ideal para desarrollo y pruebas

### Acceder a la Consola H2

1. Asegúrate de que el servidor está corriendo (`http://localhost:9000`)
2. Abre en tu navegador: **`http://localhost:9000/h2-console`**

### Credenciales de Acceso
- **Usuario:** `sa`
- **Contraseña:** (vacía - dejar en blanco)
- **JDBC URL:** `jdbc:h2:mem:testdb`

### Dentro de la Consola
Puedes ejecutar consultas SQL como:

```sql
-- Ver todas las citas
SELECT * FROM CITA;

-- Ver estructura de la tabla
DESC CITA;

-- Insertar una cita manualmente
INSERT INTO CITA (PACIENTE, FECHA, MOTIVO, ESTADO) 
VALUES ('Pedro Martínez', '2026-05-15', 'Consulta dental', 'Programada');
```

## 🏗️ Explicación de las Capas

### 1. **Controller (Controlador)**
Ubicación: `src/main/java/com/hospital/cita/controller/CitaController.java`

**Responsabilidad:** Recibir las peticiones HTTP y devolver respuestas.
- Define las rutas de la API (`/api/citas`)
- Mapea los métodos HTTP (GET, POST, etc.)
- Recibe datos del cliente y los pasa a la capa de servicio
- Devuelve respuestas HTTP (200, 201, 404, etc.)

**Ejemplo:**
```java
@GetMapping
public ResponseEntity<List<Cita>> listarTodas() {
    // Llamar al servicio para obtener los datos
    List<Cita> citas = citaService.obtenerTodas();
    return ResponseEntity.ok(citas);
}
```

### 2. **Service (Servicio)**
Ubicación: `src/main/java/com/hospital/cita/service/CitaService.java` (interfaz)
Ubicación: `src/main/java/com/hospital/cita/service/impl/CitaServiceImpl.java` (implementación)

**Responsabilidad:** Contiene la lógica de negocio de la aplicación.
- Define qué operaciones puede hacer el sistema (interfaz)
- Implementa la lógica de esas operaciones (impl)
- Valida datos
- Coordina entre el controlador y el repositorio
- Realiza transformaciones de datos si es necesario

**Ejemplo:**
```java
public class CitaServiceImpl implements CitaService {
    public List<Cita> obtenerTodas() {
        // Lógica de negocio
        return citaRepository.findAll();
    }
}
```

### 3. **Repository (Repositorio)**
Ubicación: `src/main/java/com/hospital/cita/repository/CitaRepository.java`

**Responsabilidad:** Acceder y manipular datos en la base de datos.
- Hereda de `JpaRepository` de Spring Data
- Proporciona métodos para consultar datos (findAll, findById, save, delete, etc.)
- Genera automáticamente consultas SQL
- Es la capa más cercana a la base de datos

**Ejemplo:**
```java
public interface CitaRepository extends JpaRepository<Cita, Long> {
    // Métodos heredados automáticamente:
    // findAll() - obtener todos
    // findById(Long id) - obtener por ID
    // save(Cita cita) - guardar
    // delete(Cita cita) - eliminar
}
```

### 4. **Entity (Entidad)**
Ubicación: `src/main/java/com/hospital/cita/entity/Cita.java`

**Responsabilidad:** Representar la estructura de datos en la base de datos.
- Define la tabla en la base de datos
- Especifica las columnas y sus propiedades
- Usa anotaciones JPA/Hibernate para el mapeo
- Es el modelo de datos del sistema

**Ejemplo:**
```java
@Entity
@Table(name = "CITA")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "PACIENTE")
    private String paciente;
    
    // ... más campos
}
```

## 📚 Flujo de una Solicitud

Cuando un cliente hace una solicitud, esta es el camino que sigue:

```
Cliente HTTP (Postman, navegador, etc.)
    ↓
1️⃣ Controller recibe la solicitud
    ↓
2️⃣ Controller llama a Service
    ↓
3️⃣ Service realiza lógica de negocio
    ↓
4️⃣ Service llama a Repository
    ↓
5️⃣ Repository accede a la Base de Datos H2
    ↓
6️⃣ Base de datos devuelve datos
    ↓
7️⃣ Repository devuelve datos a Service
    ↓
8️⃣ Service devuelve datos a Controller
    ↓
9️⃣ Controller devuelve respuesta HTTP
    ↓
Cliente recibe la respuesta (JSON)
```

## 🛠️ Configuración

La configuración se encuentra en: `src/main/resources/application.properties`

Propiedades importantes:
```properties
# Puerto del servidor
server.port=9000

# Configuración H2
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

## 🧪 Testing

Para ejecutar las pruebas unitarias:
```bash
mvn test
```

Las pruebas se encuentran en: `src/test/java/com/hospital/cita/CitaApplicationTests.java`

## 📝 Notas Importantes

- **Puerto:** La aplicación corre en `http://localhost:9000` (no en 8080)
- **Base de datos:** H2 en memoria, los datos se pierden al reiniciar
- **CORS:** Considera agregar configuración CORS si accedes desde otro dominio
- **Validación:** Se recomienda agregar validación de datos en los DTOs (próximas mejoras)

## 🚧 Mejoras Futuras

- [ ] Agregar DTOs para Request/Response
- [ ] Implementar manejo de excepciones personalizado
- [ ] Agregar validaciones con Bean Validation
- [ ] Implementar paginación en listados
- [ ] Agregar autenticación y autorización
- [ ] Crear más endpoints (actualizar, eliminar)
- [ ] Agregar logs con SLF4J

## 👨‍💻 Autor

Estudiante de Aplicaciones Distribuidas - UNIBE

## 📧 Contacto

Si tienes preguntas o sugerencias, contacta al equipo de desarrollo.

---

**Última actualización:** Abril 2026
