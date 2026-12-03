# Proyecto Java Unidad 3 - POO

Aplicación de escritorio Java Swing para administrar personal y productos mediante MySQL.

## Requisitos

- JDK 26
- Maven
- MySQL Server

## Base de datos

Importa `AppEmpresa.sql` en MySQL Workbench para crear y cargar la base `appempresa`.
La aplicación usa por defecto `jdbc:mysql://localhost:3306/appempresa` y el usuario `root`.
Configura la contraseña antes de iniciar la aplicación en `APP_DB_PASSWORD`. También puedes
sobrescribir la URL y el usuario con `APP_DB_URL` y `APP_DB_USER`.

En PowerShell, por ejemplo:

```powershell
$env:APP_DB_PASSWORD = "tu contraseña local"
mvn clean package
mvn exec:java
```

No guardes contraseñas en el código ni en el repositorio.
