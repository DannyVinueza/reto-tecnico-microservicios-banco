-- ==========================================
-- Archivo: BaseDatos.sql (init-multiple-databases.sql)
-- Script Inicial de Creación de Bases de Datos
-- ==========================================

-- 1. Crear base de datos para Clientes
CREATE DATABASE db_clientes;

-- 2. Crear base de datos para Cuentas
CREATE DATABASE db_cuentas;

-- ==========================================
-- NOTA TÉCNICA SOBRE LA CREACIÓN DE TABLAS (DDL):
-- ==========================================

-- El proyecto utiliza la configuración 'spring.jpa.hibernate.ddl-auto=update', 
-- lo que permite que el framework ORM (Hibernate) genere y valide automáticamente 
-- la estructura de las tablas, relaciones y restricciones (Constraints, Foreign Keys)
-- en tiempo de ejecución al levantar los microservicios por primera vez, 
-- basándose dinámicamente en el mapeo de las Entidades Java (@Entity).
-- ==========================================
