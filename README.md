# Audi Disc: primera versión

Programa de escritorio para el inventario y las ventas de una tienda. Lo hice en 2023, como proyecto de la universidad, con Java Swing y PostgreSQL. Fue la primera de las versiones del sistema.

![Pantalla de inventario](docs/capturas/inventario.png)

## Qué hace

- **Inventario:** agregar, buscar, cambiar y quitar productos, con precio de compra y de venta.
- **Ventas:** armar una venta con varios productos, calcular el cambio y la utilidad, y descontar lo vendido del inventario.
- **Registros:** buscar ventas entre dos fechas.
- **Comprobantes:** guardar en PDF una venta o un registro.

![Pantalla de ventas](docs/capturas/ventas.png)

Los productos de las capturas son inventados.

## Cómo correrlo

Hace falta Java 17 o más nuevo, Maven y Docker.

```bash
docker compose up -d
mvn compile exec:java
```

La base arranca con cinco productos inventados. Para usar otra base se cambian las variables `AUDI_DB_URL`, `AUDI_DB_USER` y `AUDI_DB_PASSWORD`; sus tablas están en [`sql/esquema.sql`](sql/esquema.sql).

## Cómo está hecho

Cada pantalla es una ventana de Swing en [`src/main/java/poo`](src/main/java/poo). `Main` guarda las consultas a la base y `Conexion` la abre. Los PDF se generan con iText.

## Estado

Se conserva como punto de partida y ya no recibe cambios; la versión actual es [audi-disc](https://github.com/cesarveraa/audi-disc). No tiene usuarios ni permisos, y varias consultas se arman juntando texto.

## Contacto

Cesar Vera: [LinkedIn](https://www.linkedin.com/in/cesar-mateo-vera) o [cesar.vera.andrade@gmail.com](mailto:cesar.vera.andrade@gmail.com).
