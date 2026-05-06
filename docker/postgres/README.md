# PostgreSQL en Docker

Este proyecto levanta PostgreSQL con Docker Compose.

## Levantar base de datos

```bash
docker compose up -d
```

## Ver logs

```bash
docker compose logs -f postgres
```

## Detener contenedor

```bash
docker compose down
```

## Eliminar contenedor y volumen (borra datos)

```bash
docker compose down -v
```

## Conexion

- Host: localhost
- Puerto: 5432
- Base de datos: tareasdb
- Usuario: postgres
- Password: 1234

La aplicacion ya tiene configurado el profile prod con:

- jdbc:postgresql://localhost:5432/tareasdb
