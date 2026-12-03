USE master;
GO
IF DB_ID('CsfEvaluaDB') IS NOT NULL
BEGIN
 ALTER DATABASE CsfEvaluaDB SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
 DROP DATABASE CsfEvaluaDB;
END
GO
CREATE DATABASE CsfEvaluaDB;
GO
USE CsfEvaluaDB;
GO
CREATE TABLE Funciones(
 id INT IDENTITY PRIMARY KEY,
 codigo NVARCHAR(2) NOT NULL UNIQUE,
 nombre NVARCHAR(40) NOT NULL,
 descripcion NVARCHAR(400) NOT NULL);
CREATE TABLE Categorias(
 id INT IDENTITY PRIMARY KEY,
 funcion_id INT NOT NULL REFERENCES Funciones(id),
 codigo NVARCHAR(10) NOT NULL UNIQUE,
 nombre NVARCHAR(120) NOT NULL,
 descripcion NVARCHAR(600) NOT NULL);
CREATE TABLE Controles(
 id INT IDENTITY PRIMARY KEY,
 categoria_id INT NOT NULL REFERENCES Categorias(id),
 codigo NVARCHAR(12) NOT NULL UNIQUE,
 descripcion NVARCHAR(600) NOT NULL);
CREATE TABLE NivelesMadurez(
 id INT IDENTITY PRIMARY KEY,
 dimension NVARCHAR(20) NOT NULL CHECK(dimension IN(N'Proceso',N'Política',N'Documentación',N'Automatización')),
 orden TINYINT NOT NULL,
 nombre NVARCHAR(40) NOT NULL,
 descripcion NVARCHAR(200) NOT NULL,
 valor DECIMAL(4,2) NOT NULL CHECK(valor BETWEEN 0 AND 0.5),
 UNIQUE(dimension,orden));
CREATE TABLE TiersCsf(
 numero TINYINT PRIMARY KEY CHECK(numero BETWEEN 1 AND 4),
 nombre NVARCHAR(40) NOT NULL,
 definicion NVARCHAR(200) NOT NULL,
 amarillo NVARCHAR(20) NOT NULL,
 verde NVARCHAR(20) NOT NULL);
CREATE TABLE Usuarios(
 id INT IDENTITY PRIMARY KEY,
 usuario NVARCHAR(30) NOT NULL UNIQUE,
 nombre NVARCHAR(100) NOT NULL,
 sal CHAR(32) NOT NULL,
 clave_hash CHAR(64) NOT NULL,
 rol NVARCHAR(15) NOT NULL CHECK(rol IN(N'Administrador',N'Evaluador',N'Lector')),
 activo BIT NOT NULL DEFAULT 1);
CREATE TABLE Evaluaciones(
 id INT IDENTITY PRIMARY KEY,
 nombre NVARCHAR(120) NOT NULL UNIQUE,
 organizacion NVARCHAR(120) NOT NULL,
 responsable NVARCHAR(100) NOT NULL,
 fecha DATE NOT NULL,
 anio_inicio SMALLINT NOT NULL CHECK(anio_inicio BETWEEN 2000 AND 2100),
 tier_objetivo TINYINT NOT NULL DEFAULT 3 CHECK(tier_objetivo BETWEEN 1 AND 4),
 estado NVARCHAR(10) NOT NULL DEFAULT N'En curso' CHECK(estado IN(N'En curso',N'Cerrada')),
 notas NVARCHAR(500) NULL,
 creado_por INT NOT NULL REFERENCES Usuarios(id),
 modificado_por NVARCHAR(30) NULL,
 fecha_cierre DATETIME2 NULL);
CREATE TABLE ResultadosControl(
 id INT IDENTITY PRIMARY KEY,
 evaluacion_id INT NOT NULL REFERENCES Evaluaciones(id) ON DELETE CASCADE,
 control_id INT NOT NULL REFERENCES Controles(id),
 proceso_id INT NOT NULL REFERENCES NivelesMadurez(id),
 politica_id INT NOT NULL REFERENCES NivelesMadurez(id),
 documentacion_id INT NOT NULL REFERENCES NivelesMadurez(id),
 automatizacion_id INT NOT NULL REFERENCES NivelesMadurez(id),
 prioridad TINYINT NOT NULL DEFAULT 0 CHECK(prioridad BETWEEN 0 AND 10),
 servicio NVARCHAR(200) NULL,
 responsable NVARCHAR(100) NULL,
 accion NVARCHAR(500) NULL,
 notas NVARCHAR(1000) NULL,
 evaluado BIT NOT NULL DEFAULT 0,
 modificado_por NVARCHAR(30) NULL,
 fecha_mod DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
 UNIQUE(evaluacion_id,control_id));
CREATE INDEX ix_resultados_evaluacion ON ResultadosControl(evaluacion_id);
CREATE TABLE PresupuestoControl(
 resultado_id INT NOT NULL REFERENCES ResultadosControl(id) ON DELETE CASCADE,
 indice TINYINT NOT NULL CHECK(indice BETWEEN 1 AND 5),
 monto DECIMAL(14,2) NOT NULL CHECK(monto>=0),
 PRIMARY KEY(resultado_id,indice));
CREATE TABLE PlanesAccion(
 resultado_id INT NOT NULL REFERENCES ResultadosControl(id) ON DELETE CASCADE,
 indice TINYINT NOT NULL CHECK(indice BETWEEN 1 AND 5),
 texto NVARCHAR(500) NOT NULL,
 PRIMARY KEY(resultado_id,indice));
CREATE TABLE Auditoria(
 id INT IDENTITY PRIMARY KEY,
 tabla NVARCHAR(40) NOT NULL,
 operacion NVARCHAR(10) NOT NULL,
 detalle NVARCHAR(500) NULL,
 usuario NVARCHAR(30) NULL,
 fecha DATETIME2 NOT NULL DEFAULT SYSDATETIME());
CREATE INDEX ix_auditoria_fecha ON Auditoria(fecha);
GO
