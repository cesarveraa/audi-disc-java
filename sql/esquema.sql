CREATE TABLE producto (
    cpro         integer PRIMARY KEY,
    producto     text NOT NULL,
    cantidad     integer NOT NULL,
    preciocompra double precision NOT NULL,
    precioventa  double precision NOT NULL,
    estado       boolean NOT NULL DEFAULT true
);

CREATE TABLE venta (
    cv     integer PRIMARY KEY,
    fecha  date NOT NULL,
    hora   time NOT NULL,
    metodo text,
    total  double precision NOT NULL,
    pago   double precision NOT NULL,
    estado boolean NOT NULL DEFAULT true
);

CREATE TABLE productovendido (
    cpro          integer PRIMARY KEY,
    cantidad      integer NOT NULL,
    preciovendido double precision NOT NULL,
    utilidad      double precision NOT NULL,
    producto_cpro integer NOT NULL REFERENCES producto (cpro)
);

CREATE TABLE ventaproducto (
    cve                  integer PRIMARY KEY,
    productovendido_cpro integer NOT NULL REFERENCES productovendido (cpro),
    venta_cv             integer NOT NULL REFERENCES venta (cv)
);
