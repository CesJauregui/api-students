# 📘 API REST de Notas de Estudiantes

API REST para gestionar **Alumnos** y sus **Calificaciones**. 
Construida con **Spring Boot**, soporta **MySQL**, y cuenta con documentación automática mediante **Swagger/OpenAPI**.

---

## 🚀 Tecnologías

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Springdoc OpenAPI (Swagger UI)
* Maven

---

## 🗄️ Modelos de datos

### Student (Alumno)

* `id` (UUID/Long, PK)
* `firstName` (String, obligatorio, 2-100)
* `lastName` (String, obligatorio, 2-100)
* `email` (String, único, válido)
* `birthDate` (LocalDate, opcional)
* `createdAt`, `updatedAt`

### Grade (Calificación)

* `id` (UUID/Long, PK)
* `studentId` (FK a Student)
* `subject` (String, obligatorio, 2-100)
* `score` (Decimal, rango 0-100 o 0-20)
* `type` (Enum/String: `EXAM`, `ASSIGNMENT`, `QUIZ`, `FINAL`)
* `date` (LocalDate)
* `createdAt`, `updatedAt`

---

## 🔗 Endpoints principales (`/api/v1`)

### Students

* `GET /students` → lista paginada
* `GET /students/{id}` → detalle de alumno
* `POST /students` → crear alumno
* `PUT /students/{id}` → actualizar
* `DELETE /students/{id}` → eliminar alumno

### Grades

* `GET /grades` → lista paginada, con filtros
* `GET /grades/{id}` → detalle calificación
* `POST /students/{studentId}/grades` → crear calificación para alumno
* `PUT /grades/{id}` → actualizar calificación
* `DELETE /grades/{id}` → eliminar

### Extras

* `GET /students/{id}/grades` → notas de un alumno
* `GET /students/{id}/grades/average` → promedio de notas de un alumno
* `GET /statistics/subjects/{subject}/average` → promedio por asignatura
* `GET /students/top?n=10` → top N estudiantes por promedio

---

## 📑 Ejemplos JSON

### Crear estudiante

```json
{
  "firstName": "Carlos",
  "lastName": "Pérez",
  "email": "carlos@example.com",
  "birthDate": "2002-05-10"
}
```

### Respuesta estudiante

```json
{
  "id": "uuid",
  "firstName": "Carlos",
  "lastName": "Pérez",
  "email": "carlos@example.com",
  "birthDate": "2002-05-10",
  "createdAt": "2025-09-20T12:34:56"
}
```

### Crear calificación

```json
{
  "subject": "Matemáticas",
  "score": 18.5,
  "type": "EXAM",
  "date": "2025-09-01"
}
```

### Respuesta calificación

```json
{
  "id": "uuid",
  "studentId": "uuid",
  "subject": "Matemáticas",
  "score": 18.5,
  "type": "EXAM",
  "date": "2025-09-01",
  "createdAt": "2025-09-02T10:00:00"
}
```

---

## ⚠️ Validaciones

* `email`: único y válido
* `firstName`/`lastName`: entre 2 y 100 caracteres
* `score`: rango válido (ej. 0-20)
* No se puede crear calificación sin alumno existente
* Política de borrado de alumnos: no se permite con notas

---

## ❌ Respuesta de error (ejemplo)

```json
{
  "timestamp": "2025-09-20T17:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": [
    "email: must be a well-formed email address",
    "firstName: size must be between 2 and 100"
  ],
  "path": "/api/v1/students"
}
```

---

## 📖 Documentación API (Swagger)

* Springdoc OpenAPI integrado
* Acceso en: `http://localhost:8080/swagger-ui/index.html`
* Configuración básica:

```java
@OpenAPIDefinition(info = @Info(title = "API Notas Estudiantes", version = "v1"))
@SpringBootApplication
public class Application { ... }
```

---

## 🧪 Tests

* **Unit tests**: servicios con Mockito
* **Integration tests**: `@SpringBootTest` con H2
* **MockMvc**: para endpoints REST
* Casos a cubrir:

    * Email duplicado
    * Score fuera de rango
    * Borrado de alumno con notas
    * Promedio de calificaciones

---

## 📌 Ejemplos cURL

Crear alumno:

```bash
curl -X POST "http://localhost:8080/api/v1/students" \
 -H "Content-Type: application/json" \
 -d '{"firstName":"Ana","lastName":"Gomez","email":"ana@g.com","birthDate":"2003-01-01"}'
```

Crear calificación:

```bash
curl -X POST "http://localhost:8080/api/v1/students/{studentId}/grades" \
 -H "Content-Type: application/json" \
 -d '{"subject":"Historia","score":15.5,"type":"EXAM","date":"2025-09-10"}'
```

---

## ✅ Checklist de entrega mínima

* [ ] CRUD Students con validaciones
* [ ] CRUD Grades vinculadas a Student
* [ ] Paginación y filtros
* [ ] Swagger UI funcionando
* [ ] Configuración MySQL
* [ ] Manejo de errores centralizado
* [ ] Tests unitarios e integración
* [ ] README con instrucciones
