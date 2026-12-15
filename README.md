# Archivo-voicebank

Registro de bancos de voz (Vocaloid y Utauloid) con JavaFX y MySQL en Docker.

## 1. Levantar la base de datos

Desde la raíz del proyecto (donde está el `Dockerfile`):

```powershell
docker build -t voicebank-mysql .
docker run -d --name voicebank -p 3307:3306 -v mysql_data:/var/lib/mysql voicebank-mysql
```

- Usa el puerto **3307** en tu PC para no chocar con un MySQL local.
- El script `docker/init.sql` solo se ejecuta la primera vez. Para rehacerlo desde cero (borra los datos):

```powershell
docker rm -f voicebank
docker volume rm mysql_data
```

y repetir los dos comandos de arriba.

## 2. Conectar MySQL Workbench

Hostname `127.0.0.1`, puerto `3307`, usuario `voicebank_user` (la contraseña está en el `Dockerfile`).

## 3. Ejecutar la aplicación

- En IntelliJ: ejecutar la clase `Launcher`.
- O por terminal: `mvnw javafx:run`

`PruebaConexion` sirve para comprobar la conexión sin abrir la ventana.
