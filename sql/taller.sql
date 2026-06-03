CREATE TABLE vehiculos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    matricula TEXT NOT NULL UNIQUE,
    marca TEXT NOT NULL,
    kilometros INTEGER NOT NULL,
    costeAcumulado REAL DEFAULT 0.0
);

CREATE TABLE reparaciones (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    idVehiculo INTEGER NOT NULL,
    fecha TEXT NOT NULL,
    descripcion TEXT NOT NULL,
    coste REAL NOT NULL,
    FOREIGN KEY (id_vehiculo) REFERENCES vehiculos(id)
);