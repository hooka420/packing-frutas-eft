-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 15-12-2026 a las 22:14:13
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `bddarki`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `bodegas`
--

CREATE TABLE `bodegas` (
  `id_bodegas` int(10) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `bodegas`
--

INSERT INTO `bodegas` (`id_bodegas`, `nombre`, `created_at`) VALUES
(1, 'Bodega Puerto Montt', '2026-12-15 21:06:19'),
(2, 'Bodega Punta Arenas', '2026-12-15 21:06:19'),
(3, 'Bodega Santiago', '2026-12-15 21:06:19'),
(4, 'Bodega Coquimbo', '2026-12-15 21:06:19');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `camiones`
--

CREATE TABLE `camiones` (
  `id_camion` int(11) NOT NULL,
  `patente` varchar(20) NOT NULL,
  `capacidad_toneladas` double NOT NULL,
  `destino` varchar(100) DEFAULT NULL,
  `estado_envio` varchar(50) DEFAULT 'En patio',
  `id_lote` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `camiones`
--

INSERT INTO `camiones` (`id_camion`, `patente`, `capacidad_toneladas`, `destino`, `estado_envio`, `id_lote`, `created_at`) VALUES
(1, 'AZBC21', 2, 'MiniMarket', 'Pendiente', 1, '2026-12-15 21:11:43'),
(2, 'AQRZ44', 2, 'Supermercado', 'Pendiente', 3, '2026-12-15 21:12:59');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `lotes_fruta`
--

CREATE TABLE `lotes_fruta` (
  `id_lote` int(10) NOT NULL,
  `tipo_fruta` varchar(264) NOT NULL,
  `kilos` double NOT NULL,
  `precio` double NOT NULL,
  `categoria` varchar(100) NOT NULL,
  `podrida` tinyint(1) NOT NULL DEFAULT 0,
  `costo_cajas` double NOT NULL,
  `id_bodegas` int(10) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `lotes_fruta`
--

INSERT INTO `lotes_fruta` (`id_lote`, `tipo_fruta`, `kilos`, `precio`, `categoria`, `podrida`, `costo_cajas`, `id_bodegas`, `created_at`) VALUES
(1, 'Cereza', 2, 1200, 'Fresca', 0, 0, 1, '2026-12-15 21:09:32'),
(3, 'Frutilla', 12, 10000, 'Embalada', 0, 10000, 3, '2026-12-15 21:11:35');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `bodegas`
--
ALTER TABLE `bodegas`
  ADD PRIMARY KEY (`id_bodegas`);

--
-- Indices de la tabla `camiones`
--
ALTER TABLE `camiones`
  ADD PRIMARY KEY (`id_camion`),
  ADD KEY `id_lote` (`id_lote`);

--
-- Indices de la tabla `lotes_fruta`
--
ALTER TABLE `lotes_fruta`
  ADD PRIMARY KEY (`id_lote`),
  ADD KEY `fk_lote_bodega` (`id_bodegas`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `bodegas`
--
ALTER TABLE `bodegas`
  MODIFY `id_bodegas` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `camiones`
--
ALTER TABLE `camiones`
  MODIFY `id_camion` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `lotes_fruta`
--
ALTER TABLE `lotes_fruta`
  MODIFY `id_lote` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `camiones`
--
ALTER TABLE `camiones`
  ADD CONSTRAINT `camiones_ibfk_1` FOREIGN KEY (`id_lote`) REFERENCES `lotes_fruta` (`id_lote`) ON DELETE SET NULL;

--
-- Filtros para la tabla `lotes_fruta`
--
ALTER TABLE `lotes_fruta`
  ADD CONSTRAINT `fk_lote_bodega` FOREIGN KEY (`id_bodegas`) REFERENCES `bodegas` (`id_bodegas`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
