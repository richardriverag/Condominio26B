USE master;
GO

IF DB_ID(N'Condominio26B') IS NULL
BEGIN
    CREATE DATABASE Condominio26B;
END;
GO

USE Condominio26B;
GO

-- base de datos de prueba