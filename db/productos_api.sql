-- Script para crear base de datos `productos_api` y tabla `productos` con datos de prueba
CREATE DATABASE IF NOT EXISTS productos_api CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE productos_api;

CREATE TABLE IF NOT EXISTS productos (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(255) NOT NULL,
  descripcion TEXT,
  precio DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  stock_disponible INT NOT NULL DEFAULT 0
);

-- 10 productos de ejemplo
INSERT INTO productos (nombre, descripcion, precio, stock_disponible) VALUES
('Laptop Gamer', 'Laptop con RTX 4060, 16GB RAM, 512GB SSD', 1599.99, 10),
('Smartphone X1', 'Pantalla 6.5", 128GB, cámara 48MP', 499.90, 25),
('Auriculares Bluetooth', 'Cancelación de ruido, 30h batería', 89.50, 50),
('Monitor 27"', '144Hz, 1ms, Full HD', 249.00, 15),
('Teclado Mecánico', 'Switches Red, retroiluminación RGB', 79.99, 40),
('Mouse Óptico', '16000 DPI, 6 botones programables', 49.99, 60),
('Disco SSD 1TB', 'NVMe M.2 2280, lectura 3500MB/s', 129.99, 30),
('Impresora Laser', 'Impresora monocromo, USB/Ethernet', 199.00, 8),
('Webcam 1080p', 'Auto enfoque, micrófono integrado', 59.90, 20),
('Smartwatch S', 'Monitor de ritmo cardíaco, GPS', 129.00, 18);
