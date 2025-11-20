@echo off
echo Empaquetando la aplicación SysCobro...

REM Cambia al directorio del proyecto
cd /d "%~dp0"

REM Limpia y empaqueta la aplicación con Maven
mvn clean package

echo Empaquetado finalizado.
echo El archivo JAR se encuentra en la carpeta 'target'.
pause


