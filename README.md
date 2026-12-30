# Pokédex - Backend

API REST para administrar los Pokémon de cada entrenador. Un entrenador puede
tener varios Pokémon.

La página web está en
[pokedex_front_juan](https://github.com/JMGVs/pokedex_front_juan).

## Tecnologías

- Java 17
- Spring Boot 3.5.16
- PostgreSQL 18
- Flyway

## Antes de empezar

- Tener instalado Java 17
- Tener PostgreSQL 18 funcionando en el puerto 5432, con el usuario `postgres`
- Tener libre el puerto 8080

Maven no se instala, ya viene incluido en el proyecto.

## Cómo ejecutarlo

Todo se hace desde la terminal. Elegir **una** de las dos opciones y cambiar
`su_contraseña` por la contraseña de PostgreSQL de su computadora.

### Opción 1: PowerShell

```powershell
# 1. Descargar el proyecto
git clone https://github.com/JMGVs/pokedex_back_juan.git
cd pokedex_back_juan

# 2. Poner la contraseña
$env:DB_PASSWORD = 'su_contraseña'
$env:PGPASSWORD = $env:DB_PASSWORD

# 3. Crear la base de datos vacía
& "C:\Program Files\PostgreSQL\18\bin\psql.exe" -U postgres -c "CREATE DATABASE juan_pokedex;"

# 4. Iniciar
.\mvnw.cmd spring-boot:run
```

### Opción 2: Git Bash

```bash
# 1. Descargar el proyecto
git clone https://github.com/JMGVs/pokedex_back_juan.git
cd pokedex_back_juan

# 2. Poner la contraseña
export DB_PASSWORD='su_contraseña'
export PGPASSWORD="$DB_PASSWORD"

# 3. Crear la base de datos vacía
"/c/Program Files/PostgreSQL/18/bin/psql.exe" -U postgres -c "CREATE DATABASE juan_pokedex;"

# 4. Iniciar
./mvnw spring-boot:run
```

El paso 3 debe responder `CREATE DATABASE` y solo se hace la primera vez. Si
PostgreSQL está instalado en otra carpeta, cambiar esa ruta.

Al iniciar, Flyway crea las tablas y agrega 3 entrenadores y 15 Pokémon. Los
scripts están en `src/main/resources/db/migration`.

### Comprobar que funciona

Abrir [http://localhost:8080/api/pokemon](http://localhost:8080/api/pokemon), o
ejecutar en otra terminal:

```bash
curl.exe http://localhost:8080/api/pokemon
```

Debe mostrar la lista de Pokémon. Para detener el proyecto, presionar
`Ctrl + C`.

## Endpoints

| Método | Ruta | Qué hace |
|---|---|---|
| GET | `/api/entrenadores` | Lista los entrenadores |
| GET | `/api/pokemon` | Lista los Pokémon |
| POST | `/api/pokemon` | Registra un Pokémon |
| PATCH | `/api/pokemon/{id}/nivel` | Edita el nivel |
| DELETE | `/api/pokemon/{id}` | Elimina un Pokémon |


## Validaciones

- El nombre, el tipo, el nivel y el entrenador son obligatorios
- El nivel va de 1 a 100 y la vida de 0 a 100
- El segundo tipo debe ser diferente al primero
- La fecha de captura no puede ser futura

Cuando un dato está mal, la respuesta indica qué campo hay que corregir.

## Postman

Importar `postman/pokedex.postman_collection.json`. En "Editar nivel" y
"Eliminar pokemon", cambiar el `4` de la ruta por el id que devuelve
"Registrar pokemon".

## Autor
Juan Manuel Gonzalez Vasquez