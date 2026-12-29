# Pokédex - Backend

API REST para administrar los Pokémon de cada entrenador. Un entrenador puede
tener varios Pokémon.

La página web está en
[pokedex_front_juan](https://github.com/JMGVs/pokedex_front_juan).

## Tecnologías

- Java 17
- Spring Boot 3
- PostgreSQL 18
- Flyway

## Cómo ejecutarlo

**1. Crear la base de datos**

En pgAdmin o en psql, con el usuario `postgres`:

```sql
CREATE DATABASE pokedex;
```

Solo se crea vacía. Las tablas, los 3 entrenadores y los 15 Pokémon se agregan
solos al iniciar el proyecto.

**2. Descargar el proyecto**

```powershell
git clone https://github.com/JMGVs/pokedex_back_juan.git
cd pokedex_back_juan
```

**3. Poner la contraseña e iniciar**

En PowerShell, con la contraseña del usuario `postgres` de su propia
computadora:

```powershell
$env:DB_PASSWORD = "su_contraseña"
.\mvnw.cmd spring-boot:run
```

**4. Comprobar que funciona**

Abrir [http://localhost:8080/api/pokemon](http://localhost:8080/api/pokemon).
Debe mostrar la lista de Pokémon.

La colección de Postman está en la carpeta `postman`.