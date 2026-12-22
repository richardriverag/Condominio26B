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

IF OBJECT_ID(N'dbo.PruebaConexion', N'U') IS NULL
BEGIN
    CREATE TABLE PruebaConexion (
        id INT IDENTITY(1,1) PRIMARY KEY,
        mensaje VARCHAR(100) NOT NULL,
        fecha DATETIME DEFAULT GETDATE()
    );
END;
GO

INSERT INTO PruebaConexion (mensaje)
VALUES 
    ('Primer registro de prueba desde SSMS'),
    ('Segundo registro de prueba desde SSMS');
GO

SELECT * FROM PruebaConexion;