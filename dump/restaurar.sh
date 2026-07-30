#!/bin/bash
# Restaura los datos de prueba en la base de datos que corre en Docker.
# Uso: ejecutar con la base ya levantada (docker compose up -d).

docker cp dump/biblioteca.dump biblioteca-db:/tmp/biblioteca.dump
docker exec -t biblioteca-db pg_restore -U admin -d biblioteca --clean --if-exists /tmp/biblioteca.dump

echo "Datos restaurados."