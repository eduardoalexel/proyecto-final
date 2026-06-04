-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 04-06-2026 a las 23:45:05
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `inventario_tienda`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categorias`
--

CREATE TABLE `categorias` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `categorias`
--

INSERT INTO `categorias` (`id`, `nombre`) VALUES
(1, 'Celulares'),
(2, 'Audifonos'),
(3, 'Tenis'),
(4, 'Computadoras'),
(5, 'Mouse'),
(6, 'Teclados'),
(7, 'Cuadernos'),
(8, 'Lapiceros'),
(9, 'Carpetas'),
(11, 'Colores'),
(12, 'Impresoras');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

CREATE TABLE `productos` (
  `id` int(11) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `precio` double NOT NULL,
  `existencias` int(11) NOT NULL DEFAULT 0,
  `categoria_id` int(11) DEFAULT NULL,
  `fecha_registro` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`id`, `nombre`, `precio`, `existencias`, `categoria_id`, `fecha_registro`) VALUES
(1, 'iPhone 15', 18000, 6, 1, '2026-06-04 17:22:38'),
(2, 'Samsung Galaxy A55', 8999, 11, 1, '2026-06-04 17:23:19'),
(3, 'HP Laptop 15', 12500, 10, 4, '2026-06-04 17:24:05'),
(4, 'Lenovo ThinkPad', 18500, 8, 4, '2026-06-04 17:25:25'),
(6, 'Redragon Cobra', 559, 6, 5, '2026-06-04 17:26:31'),
(7, 'Redragon Kumara', 955, 5, 6, '2026-06-04 17:27:03'),
(8, 'Cuaderno Profesional', 84, 12, 7, '2026-06-04 17:29:04'),
(9, 'JBL Tune 510BT', 1399, 12, 2, '2026-06-04 17:29:37'),
(10, 'Lapicero Bic Negro', 13, 18, 8, '2026-06-04 17:35:30'),
(11, 'Resaltador Sharpie', 35, 23, 8, '2026-06-04 17:36:52'),
(12, 'Xiaomi Redmi Note 13', 5999, 6, 1, '2026-06-04 17:37:45'),
(13, 'Dell Inspiron', 15500, 7, 4, '2026-06-04 17:38:19'),
(14, 'HP Ink Tank 315', 3500, 5, 12, '2026-06-04 17:51:44'),
(15, 'HyperX Alloy', 1800, 6, 6, '2026-06-04 17:52:38'),
(16, 'HP Mouse X200', 250, 8, 5, '2026-06-04 17:53:22'),
(17, 'Nike Air Force 1', 2800, 5, 3, '2026-06-04 18:08:45'),
(18, 'Norma', 36, 8, 11, '2026-06-04 18:13:23'),
(19, 'vinci', 43, 9, 11, '2026-06-04 18:14:04'),
(20, 'Adidas Grand Court', 1900, 8, 3, '2026-06-04 18:15:35'),
(21, 'Puma Smash V2', 1600, 12, 3, '2026-06-04 18:16:40'),
(22, 'Moto E7', 3700, 8, 1, '2026-06-04 18:24:07'),
(23, 'lenovo', 27000, 6, 4, '2026-06-04 19:11:09');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `ventas`
--

CREATE TABLE `ventas` (
  `id` int(11) NOT NULL,
  `producto_id` int(11) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `total` double NOT NULL,
  `fecha` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `ventas`
--

INSERT INTO `ventas` (`id`, `producto_id`, `cantidad`, `total`, `fecha`) VALUES
(1, 2, 2, 17998, '2026-06-04 17:27:31'),
(2, 10, 2, 26, '2026-06-04 17:38:48');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `categorias`
--
ALTER TABLE `categorias`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `productos`
--
ALTER TABLE `productos`
  ADD PRIMARY KEY (`id`),
  ADD KEY `categoria_id` (`categoria_id`);

--
-- Indices de la tabla `ventas`
--
ALTER TABLE `ventas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `producto_id` (`producto_id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `categorias`
--
ALTER TABLE `categorias`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT de la tabla `productos`
--
ALTER TABLE `productos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT de la tabla `ventas`
--
ALTER TABLE `ventas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `productos`
--
ALTER TABLE `productos`
  ADD CONSTRAINT `productos_ibfk_1` FOREIGN KEY (`categoria_id`) REFERENCES `categorias` (`id`);

--
-- Filtros para la tabla `ventas`
--
ALTER TABLE `ventas`
  ADD CONSTRAINT `ventas_ibfk_1` FOREIGN KEY (`producto_id`) REFERENCES `productos` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
