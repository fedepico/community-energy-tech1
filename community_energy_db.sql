-- ============================================================================
-- Script de creación de la base de datos COMMUNITY ENERGY DB
-- Sistema de Gestión de Comunidades Energéticas
-- ============================================================================
-- Descripción: Base de datos para gestionar comunidades energéticas que
--              generan, distribuyen y consumen energía limpia de forma
--              colectiva (solar, eólica, hidrógeno verde).
-- Autor: Sistema de Gestión Energética Comunitaria
-- Fecha: Noviembre 2025
-- ============================================================================

-- Crear la base de datos si no existe
CREATE DATABASE IF NOT EXISTS community_energy_db;
USE community_energy_db;

-- ============================================================================
-- TABLA: communities
-- Descripción: Almacena información sobre las comunidades energéticas
-- ============================================================================
CREATE TABLE communities (
    community_id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL COMMENT 'Nombre de la comunidad energética',
    region VARCHAR(50) NOT NULL COMMENT 'Región o departamento (ej: Antioquia)',
    poblacion INT NOT NULL COMMENT 'Número de personas en la comunidad',
    anyo_inicio INT NOT NULL COMMENT 'Año de inicio de la iniciativa',
    meta_energia_MW DECIMAL(10,3) NOT NULL COMMENT 'Meta de generación en megavatios',
    INDEX idx_region (region),
    INDEX idx_anyo_inicio (anyo_inicio)
) COMMENT='Comunidades energéticas participantes';

-- ============================================================================
-- TABLA: households
-- Descripción: Hogares participantes en cada comunidad energética
-- ============================================================================
CREATE TABLE households (
    household_id INT PRIMARY KEY AUTO_INCREMENT,
    community_id INT NOT NULL COMMENT 'Comunidad a la que pertenece',
    direccion VARCHAR(150) NOT NULL COMMENT 'Dirección del hogar',
    num_residentes INT NOT NULL COMMENT 'Número de personas en el hogar',
    nivel_socioeco VARCHAR(2) NOT NULL COMMENT 'Nivel socioeconómico (A, B, C, D)',
    CONSTRAINT fk_households_community
        FOREIGN KEY (community_id) REFERENCES communities(community_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    INDEX idx_community (community_id),
    INDEX idx_nivel_socioeco (nivel_socioeco)
) COMMENT='Hogares participantes en comunidades energéticas';

-- ============================================================================
-- TABLA: energy_projects
-- Descripción: Proyectos de energía limpia en las comunidades
-- ============================================================================
CREATE TABLE energy_projects (
    project_id INT PRIMARY KEY AUTO_INCREMENT,
    community_id INT NOT NULL COMMENT 'Comunidad donde está el proyecto',
    tipo_proyecto VARCHAR(30) NOT NULL COMMENT 'Tipo: solar, eólica, hidrógeno',
    capacidad_MW DECIMAL(10,3) NOT NULL COMMENT 'Capacidad instalada en MW',
    fecha_lanzamiento DATE NOT NULL COMMENT 'Fecha de inicio de operaciones',
    estado VARCHAR(20) NOT NULL COMMENT 'Estado: operativo, en_construccion, planeacion',
    CONSTRAINT fk_projects_community
        FOREIGN KEY (community_id) REFERENCES communities(community_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    INDEX idx_tipo_proyecto (tipo_proyecto),
    INDEX idx_estado (estado),
    INDEX idx_community_project (community_id)
) COMMENT='Proyectos de energía limpia instalados';

-- ============================================================================
-- TABLA: equipments
-- Descripción: Equipos instalados (paneles, turbinas, electrolizadores)
-- ============================================================================
CREATE TABLE equipments (
    equipment_id INT PRIMARY KEY AUTO_INCREMENT,
    project_id INT NOT NULL COMMENT 'Proyecto al que pertenece',
    tipo_equipo VARCHAR(50) NOT NULL COMMENT 'Tipo: panel_solar, turbina_eolica, electrolizador_hidrogeno',
    fabricante VARCHAR(100) NOT NULL COMMENT 'Marca o fabricante del equipo',
    fecha_instalacion DATE NOT NULL COMMENT 'Fecha de instalación',
    capacidad_kW DECIMAL(10,3) NOT NULL COMMENT 'Capacidad en kilovatios',
    CONSTRAINT fk_equipments_project
        FOREIGN KEY (project_id) REFERENCES energy_projects(project_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    INDEX idx_tipo_equipo (tipo_equipo),
    INDEX idx_project (project_id)
) COMMENT='Equipos instalados en proyectos energéticos';

-- ============================================================================
-- TABLA: generation_records
-- Descripción: Registros de generación de energía por equipo
-- ============================================================================
CREATE TABLE generation_records (
    gen_record_id INT PRIMARY KEY AUTO_INCREMENT,
    equipment_id INT NOT NULL COMMENT 'Equipo que generó la energía',
    fecha_registro DATE NOT NULL COMMENT 'Fecha del registro',
    generacion_kWh DECIMAL(12,3) NOT NULL COMMENT 'Energía generada en kWh',
    exportacion_red_kWh DECIMAL(12,3) NOT NULL DEFAULT 0 COMMENT 'Energía exportada a la red',
    CONSTRAINT fk_generation_equipment
        FOREIGN KEY (equipment_id) REFERENCES equipments(equipment_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    INDEX idx_fecha_registro (fecha_registro),
    INDEX idx_equipment (equipment_id)
) COMMENT='Registros de generación de energía';

-- ============================================================================
-- TABLA: consumption_records
-- Descripción: Registros de consumo de energía por hogar
-- ============================================================================
CREATE TABLE consumption_records (
    cons_record_id INT PRIMARY KEY AUTO_INCREMENT,
    household_id INT NOT NULL COMMENT 'Hogar que consume la energía',
    fecha_registro DATE NOT NULL COMMENT 'Fecha del registro',
    consumo_kWh DECIMAL(12,3) NOT NULL COMMENT 'Energía consumida en kWh',
    importacion_red_kWh DECIMAL(12,3) NOT NULL DEFAULT 0 COMMENT 'Energía importada de la red',
    CONSTRAINT fk_consumption_household
        FOREIGN KEY (household_id) REFERENCES households(household_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    INDEX idx_fecha_consumo (fecha_registro),
    INDEX idx_household (household_id)
) COMMENT='Registros de consumo de energía por hogar';

-- ============================================================================
-- TABLA: training_sessions
-- Descripción: Sesiones de capacitación en energías limpias
-- ============================================================================
CREATE TABLE training_sessions (
    session_id INT PRIMARY KEY AUTO_INCREMENT,
    community_id INT NOT NULL COMMENT 'Comunidad donde se realizó',
    tema VARCHAR(150) NOT NULL COMMENT 'Tema de la capacitación',
    fecha_sesion DATE NOT NULL COMMENT 'Fecha de la sesión',
    num_asistentes INT NOT NULL COMMENT 'Número de asistentes',
    CONSTRAINT fk_training_community
        FOREIGN KEY (community_id) REFERENCES communities(community_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    INDEX idx_fecha_sesion (fecha_sesion),
    INDEX idx_community_training (community_id)
) COMMENT='Sesiones de capacitación en energías renovables';

-- ============================================================================
-- TABLA: state_incentives
-- Descripción: Incentivos estatales otorgados a proyectos
-- ============================================================================
CREATE TABLE state_incentives (
    incentive_id INT PRIMARY KEY AUTO_INCREMENT,
    project_id INT NOT NULL COMMENT 'Proyecto que recibe el incentivo',
    tipo_incentivo VARCHAR(50) NOT NULL COMMENT 'Tipo: subsidio, bono, credito_blando',
    monto_USD DECIMAL(12,2) NOT NULL COMMENT 'Monto del incentivo en USD',
    fecha_aprobacion DATE NOT NULL COMMENT 'Fecha de aprobación',
    CONSTRAINT fk_incentives_project
        FOREIGN KEY (project_id) REFERENCES energy_projects(project_id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    INDEX idx_tipo_incentivo (tipo_incentivo),
    INDEX idx_project_incentive (project_id)
) COMMENT='Incentivos estatales para proyectos energéticos';

-- ============================================================================
-- DATOS DE EJEMPLO - COMMUNITIES
-- ============================================================================
INSERT INTO communities (nombre, region, poblacion, anyo_inicio, meta_energia_MW) VALUES
('Comunidad Solar Paz', 'Antioquia', 450, 2020, 1.500),
('Energía Verde Valle', 'Valle del Cauca', 680, 2019, 2.300),
('Viento Sostenible Norte', 'Atlántico', 320, 2021, 1.800),
('Hidrógeno Limpio Caribe', 'Bolívar', 510, 2022, 3.200),
('Sol y Agua Andina', 'Cundinamarca', 780, 2018, 2.800),
('Renovables Santander', 'Santander', 420, 2021, 1.600),
('Eólica Guajira', 'La Guajira', 890, 2017, 5.400);

-- ============================================================================
-- DATOS DE EJEMPLO - HOUSEHOLDS
-- ============================================================================
INSERT INTO households (community_id, direccion, num_residentes, nivel_socioeco) VALUES
-- Comunidad Solar Paz (community_id = 1)
(1, 'Calle 45 #23-15', 4, 'B'),
(1, 'Carrera 12 #67-89', 3, 'C'),
(1, 'Avenida Principal #34-56', 5, 'B'),
(1, 'Calle 78 #45-23', 2, 'C'),
(1, 'Carrera 89 #12-34', 6, 'D'),
-- Energía Verde Valle (community_id = 2)
(2, 'Calle 123 #45-67', 4, 'A'),
(2, 'Carrera 56 #78-90', 3, 'B'),
(2, 'Avenida del Sol #23-45', 5, 'B'),
(2, 'Calle 90 #34-56', 4, 'C'),
-- Viento Sostenible Norte (community_id = 3)
(3, 'Carrera 23 #45-12', 3, 'B'),
(3, 'Calle 67 #89-23', 4, 'C'),
(3, 'Avenida Norte #12-34', 5, 'B'),
-- Hidrógeno Limpio Caribe (community_id = 4)
(4, 'Calle Mar #45-67', 4, 'B'),
(4, 'Carrera Playa #23-45', 6, 'C'),
(4, 'Avenida Costa #78-90', 3, 'A'),
-- Sol y Agua Andina (community_id = 5)
(5, 'Carrera Montaña #12-34', 5, 'B'),
(5, 'Calle Sierra #56-78', 4, 'B'),
(5, 'Avenida Páramo #90-12', 7, 'D'),
-- Renovables Santander (community_id = 6)
(6, 'Calle Principal #34-56', 3, 'C'),
(6, 'Carrera Central #67-89', 4, 'B'),
-- Eólica Guajira (community_id = 7)
(7, 'Calle Viento #12-34', 5, 'C'),
(7, 'Carrera Brisa #45-67', 6, 'D'),
(7, 'Avenida Aire #78-90', 4, 'B');

-- ============================================================================
-- DATOS DE EJEMPLO - ENERGY_PROJECTS
-- ============================================================================
INSERT INTO energy_projects (community_id, tipo_proyecto, capacidad_MW, fecha_lanzamiento, estado) VALUES
(1, 'solar', 1.500, '2020-06-15', 'operativo'),
(2, 'solar', 2.300, '2019-08-20', 'operativo'),
(3, 'eolica', 1.800, '2021-03-10', 'operativo'),
(4, 'hidrogeno', 3.200, '2022-11-05', 'en_construccion'),
(5, 'solar', 2.800, '2018-05-25', 'operativo'),
(5, 'hidrogeno', 1.200, '2023-02-14', 'planeacion'),
(6, 'solar', 1.600, '2021-09-18', 'operativo'),
(7, 'eolica', 5.400, '2017-12-01', 'operativo');

-- ============================================================================
-- DATOS DE EJEMPLO - EQUIPMENTS
-- ============================================================================
INSERT INTO equipments (project_id, tipo_equipo, fabricante, fecha_instalacion, capacidad_kW) VALUES
-- Proyecto 1 (Solar Paz)
(1, 'panel_solar', 'SunPower', '2020-06-15', 350.000),
(1, 'panel_solar', 'SunPower', '2020-06-15', 350.000),
(1, 'panel_solar', 'Canadian Solar', '2020-06-20', 380.000),
(1, 'panel_solar', 'Canadian Solar', '2020-06-20', 380.000),
-- Proyecto 2 (Verde Valle)
(2, 'panel_solar', 'JinkoSolar', '2019-08-20', 420.000),
(2, 'panel_solar', 'JinkoSolar', '2019-08-25', 420.000),
(2, 'panel_solar', 'Trina Solar', '2019-09-01', 450.000),
-- Proyecto 3 (Viento Norte)
(3, 'turbina_eolica', 'Vestas', '2021-03-10', 600.000),
(3, 'turbina_eolica', 'Vestas', '2021-03-15', 600.000),
(3, 'turbina_eolica', 'Siemens Gamesa', '2021-03-20', 600.000),
-- Proyecto 4 (Hidrógeno Caribe)
(4, 'electrolizador_hidrogeno', 'Nel Hydrogen', '2022-11-05', 1000.000),
(4, 'electrolizador_hidrogeno', 'ITM Power', '2022-11-10', 1100.000),
-- Proyecto 5 (Sol Andina)
(5, 'panel_solar', 'LONGi Solar', '2018-05-25', 400.000),
(5, 'panel_solar', 'LONGi Solar', '2018-05-25', 400.000),
(5, 'panel_solar', 'First Solar', '2018-06-01', 450.000),
-- Proyecto 7 (Renovables Santander)
(7, 'panel_solar', 'JA Solar', '2021-09-18', 390.000),
(7, 'panel_solar', 'JA Solar', '2021-09-20', 390.000),
-- Proyecto 8 (Eólica Guajira)
(8, 'turbina_eolica', 'GE Renewable', '2017-12-01', 1800.000),
(8, 'turbina_eolica', 'GE Renewable', '2017-12-01', 1800.000),
(8, 'turbina_eolica', 'Nordex', '2017-12-05', 2000.000);

-- ============================================================================
-- DATOS DE EJEMPLO - GENERATION_RECORDS
-- ============================================================================
INSERT INTO generation_records (equipment_id, fecha_registro, generacion_kWh, exportacion_red_kWh) VALUES
-- Octubre 2025
(1, '2025-10-15', 1250.500, 200.000),
(1, '2025-10-16', 1180.300, 150.000),
(2, '2025-10-15', 1260.800, 210.000),
(2, '2025-10-16', 1190.400, 160.000),
(3, '2025-10-15', 1350.200, 250.000),
(4, '2025-10-15', 1340.600, 240.000),
(5, '2025-10-15', 1480.900, 300.000),
(6, '2025-10-15', 1470.200, 290.000),
(7, '2025-10-15', 1580.400, 350.000),
(8, '2025-10-15', 2100.600, 450.000),
(9, '2025-10-15', 2080.300, 440.000),
(10, '2025-10-15', 2120.800, 460.000),
-- Noviembre 2025
(1, '2025-11-01', 1270.400, 210.000),
(1, '2025-11-02', 1285.600, 220.000),
(2, '2025-11-01', 1275.900, 215.000),
(3, '2025-11-01', 1365.700, 260.000),
(5, '2025-11-01', 1495.300, 310.000),
(8, '2025-11-01', 2115.800, 455.000),
(9, '2025-11-01', 2095.400, 445.000),
(13, '2025-11-01', 1420.600, 280.000),
(14, '2025-11-01', 1410.300, 275.000),
(18, '2025-11-01', 6200.500, 1500.000),
(19, '2025-11-01', 6180.300, 1480.000);

-- ============================================================================
-- DATOS DE EJEMPLO - CONSUMPTION_RECORDS
-- ============================================================================
INSERT INTO consumption_records (household_id, fecha_registro, consumo_kWh, importacion_red_kWh) VALUES
-- Octubre 2025
(1, '2025-10-15', 350.500, 50.000),
(2, '2025-10-15', 280.300, 30.000),
(3, '2025-10-15', 420.800, 70.000),
(4, '2025-10-15', 210.200, 20.000),
(5, '2025-10-15', 480.600, 90.000),
(6, '2025-10-15', 390.400, 60.000),
(7, '2025-10-15', 320.700, 40.000),
(8, '2025-10-15', 450.300, 75.000),
(9, '2025-10-15', 380.900, 55.000),
(10, '2025-10-15', 310.500, 35.000),
-- Noviembre 2025
(1, '2025-11-01', 360.200, 52.000),
(2, '2025-11-01', 285.600, 32.000),
(3, '2025-11-01', 425.400, 72.000),
(4, '2025-11-01', 215.800, 22.000),
(5, '2025-11-01', 485.300, 92.000),
(6, '2025-11-01', 395.700, 62.000),
(7, '2025-11-01', 325.900, 42.000),
(8, '2025-11-01', 455.100, 77.000),
(11, '2025-11-01', 340.600, 45.000),
(12, '2025-11-01', 410.300, 68.000),
(13, '2025-11-01', 370.800, 53.000),
(15, '2025-11-01', 520.400, 95.000),
(16, '2025-11-01', 430.700, 73.000);

-- ============================================================================
-- DATOS DE EJEMPLO - TRAINING_SESSIONS
-- ============================================================================
INSERT INTO training_sessions (community_id, tema, fecha_sesion, num_asistentes) VALUES
(1, 'Instalación de paneles solares', '2025-09-10', 35),
(1, 'Mantenimiento de sistemas fotovoltaicos', '2025-10-05', 28),
(2, 'Eficiencia energética en el hogar', '2025-08-15', 42),
(2, 'Gestión de energía comunitaria', '2025-10-20', 38),
(3, 'Tecnología de turbinas eólicas', '2025-09-25', 31),
(4, 'Introducción al hidrógeno verde', '2025-10-12', 45),
(5, 'Energías renovables y medio ambiente', '2025-09-08', 52),
(5, 'Almacenamiento de energía', '2025-10-30', 44),
(6, 'Instalación de paneles solares', '2025-10-18', 29),
(7, 'Operación de parques eólicos', '2025-09-15', 37),
(7, 'Seguridad en instalaciones energéticas', '2025-11-05', 41);

-- ============================================================================
-- DATOS DE EJEMPLO - STATE_INCENTIVES
-- ============================================================================
INSERT INTO state_incentives (project_id, tipo_incentivo, monto_USD, fecha_aprobacion) VALUES
(1, 'subsidio', 120000.00, '2020-05-10'),
(2, 'credito_blando', 180000.00, '2019-07-15'),
(3, 'bono', 95000.00, '2021-02-20'),
(4, 'subsidio', 250000.00, '2022-10-05'),
(5, 'credito_blando', 210000.00, '2018-04-18'),
(7, 'subsidio', 135000.00, '2021-08-12'),
(8, 'bono', 320000.00, '2017-11-01');

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================
