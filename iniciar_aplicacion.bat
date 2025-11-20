@echo off
echo Iniciando XAMPP...

REM Ruta de XAMPP - Ajusta esta ruta según donde tengas instalado XAMPP
set XAMPP_PATH=C:\xampp

REM Inicia MySQL de XAMPP
echo Iniciando MySQL...
start "" /min "%XAMPP_PATH%\mysql_start.bat"

REM Espera 5 segundos para que MySQL se inicie completamente
timeout /t 5 /nobreak > nul

echo MySQL iniciado correctamente.

REM Cambia al directorio del proyecto
cd /d "%~dp0"

REM Inicia la aplicación Java con Maven
echo Iniciando la aplicación SysCobro...
mvn clean javafx:run

REM Si prefieres usar el JAR empaquetado (necesitas crear el JAR primero con 'mvn package')
REM java -jar target\SysCobro-1.0.jar

echo Aplicación finalizada.
pause


