# Proyecto: API REST - Clínica Veterinaria

## Descripción general

API REST para una clínica veterinaria desarrollada con **Spring Boot**. El sistema gestiona dos entidades principales: `Mascota` y `Dueño`, con una relación donde cada mascota tiene asociado un único dueño responsable.

El objetivo es que esta API pueda ser consumida tanto por una aplicación web como por una aplicación móvil.

---

## Perfil del desarrollador

- Estudiante de programación sin experiencia laboral.
- Está aprendiendo Spring Boot y desarrollo de APIs REST.
- Necesita explicaciones didácticas y educativas.
- Prefiere avanzar paso a paso, consolidando cada concepto antes de seguir.

---

## Stack tecnológico

- **Lenguaje:** Java
- **Framework:** Spring Boot
- **Persistencia:** Spring Data JPA
- **Base de datos:** mysql
- **Gestor de dependencias:** Maven 

---

## Modelo de datos

### Entidad: Mascota

| Campo   | Tipo     |
|---------|----------|
| id      | Long (PK)|
| nombre  | String   |
| especie | String   |
| raza    | String   |
| color   | String   |

### Entidad: Dueño

| Campo    | Tipo     |
|----------|----------|
| id       | Long (PK)|
| dni      | String   |
| nombre   | String   |
| apellido | String   |
| celular  | String   |

### Relación

- Una `Mascota` tiene **un solo** `Dueño` (relación `@ManyToOne` desde Mascota hacia Dueño).
- Un `Dueño` puede tener **múltiples** mascotas (`@OneToMany` desde Dueño, si se necesita la navegación inversa).

---

## Requerimientos funcionales

### 1. CRUD completo de Mascotas
- `GET /mascotas` → listar todas
- `GET /mascotas/{id}` → obtener por ID
- `POST /mascotas` → crear
- `PUT /mascotas/{id}` → actualizar
- `DELETE /mascotas/{id}` → eliminar

### 2. CRUD completo de Dueños
- `GET /duenos` → listar todos
- `GET /duenos/{id}` → obtener por ID
- `POST /duenos` → crear
- `PUT /duenos/{id}` → actualizar
- `DELETE /duenos/{id}` → eliminar

### 3. Consulta filtrada de mascotas
- `GET /mascotas/caniche` (o similar) → obtener todas las mascotas de especie **"perro"** y raza **"caniche"**

### 4. Consulta combinada Mascota + Dueño (con patrón DTO)
- `GET /mascotas/{id}/detalle` (o similar) → devuelve un objeto con:
  - `nombre_mascota`
  - `especie`
  - `raza`
  - `nombre_duenio`
  - `apellido_duenio`
- **Importante:** Esta respuesta debe construirse usando el patrón **DTO (Data Transfer Object)**, no devolviendo la entidad directamente.

---



## Patrones y conceptos clave a aplicar

- **Arquitectura en capas:** Controller → Service → Repository
- **Spring Data JPA** para acceso a base de datos
- **DTO (Data Transfer Object):** Para el requerimiento 4, evitar exponer entidades directamente
- **ResponseEntity:** Para manejar respuestas HTTP con códigos de estado apropiados
- **Inyección de dependencias** con `@Autowired` o constructores

---

## Notas adicionales

- El estudiante está aprendiendo, por lo que se prefieren explicaciones paso a paso.
- No asumir que domina un concepto solo porque resolvió un ejercicio anterior.
- Usar documentación oficial de Spring como referencia cuando sea posible.
- Avanzar al siguiente concepto solo cuando el estudiante lo indique.
