<div align="center">

# 🚀 docenteuam

### API REST para la gestión de carreras

<p>
  <em>Desarrollada con Spring Boot, persistencia en PostgreSQL y verificada con Postman.</em>
</p>

</div>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring%20Boot-REST-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/PostgreSQL-Database-336791?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL" />
  <img src="https://img.shields.io/badge/Postman-Tested-FF6C37?style=for-the-badge&logo=postman&logoColor=white" alt="Postman" />
</p>

---

## ✨ Descripción

`docenteuam` es una **API REST** construida con **Spring Boot** que expone operaciones CRUD para la entidad `Carrera`.
El proyecto sigue una estructura simple, clara y orientada a buenas prácticas para aplicaciones web con persistencia de datos.

## 🛠️ Tecnologías

- **Java**
- **Spring Boot**
- **Spring Data JPA**
- **PostgreSQL**
- **Postman**

## 📦 Funcionalidades

- ✅ Listar carreras
- ✅ Consultar una carrera por ID
- ✅ Crear una carrera
- ✅ Actualizar una carrera
- ✅ Eliminar una carrera

## 🗄️ Base de datos

La aplicación utiliza **PostgreSQL** como motor de base de datos.

> ⚠️ La configuración de conexión debe definirse de forma segura en `src/main/resources/application.properties` o mediante variables de entorno.

## 🔗 Endpoints

### 📋 Listar carreras

```http
GET /api/carreras
```

### 🔎 Consultar carrera por ID

```http
GET /api/carreras/{id}
```

### ➕ Crear carrera

```http
POST /api/carreras
```

Body JSON de ejemplo:

```json
{
  "nombre": "Ingeniería en Sistemas",
  "descripcion": "Carrera enfocada en desarrollo de software"
}
```

### ✏️ Actualizar carrera

```http
PUT /api/carreras/{id}
```

### 🗑️ Eliminar carrera

```http
DELETE /api/carreras/{id}
```

## 🧪 Verificación

La API fue verificada con **Postman** mediante pruebas de:

- `GET`
- `POST`
- `PUT`
- `DELETE`

## ▶️ Ejecución

1. Configura la conexión a PostgreSQL.
2. Ejecuta la aplicación Spring Boot.
3. Prueba los endpoints desde Postman o cualquier cliente HTTP.

## 📝 Recomendación para Postman

Para operaciones `POST` y `PUT`, envía el cuerpo en formato **raw JSON** y usa el encabezado:

```http
Content-Type: application/json
```

---

<p align="center">
  <strong>Hecho con 💙 para una gestión sencilla y moderna de carreras</strong>
</p>



