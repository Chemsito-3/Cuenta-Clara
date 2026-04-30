CREATE DATABASE cuenta_clara;
USE cuenta_clara;

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    contacto VARCHAR(50)
);

CREATE TABLE deudas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT,
    monto DECIMAL(10,2),
    fecha DATE,
    FOREIGN KEY (id_cliente) REFERENCES clientes(id)
);