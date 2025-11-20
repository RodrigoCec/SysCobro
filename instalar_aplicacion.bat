@echo off
echo ===================================================
echo    INSTALADOR DE SYSCOBRO
echo ===================================================
echo.

REM Verifica si XAMPP está instalado
if exist "C:\xampp" (
    echo [✓] XAMPP encontrado en C:\xampp
    set XAMPP_PATH=C:\xampp
) else (
    echo [!] XAMPP no encontrado en la ruta predeterminada.
    echo Por favor, ingrese la ruta de instalación de XAMPP:
    set /p XAMPP_PATH="> "
    
    if not exist "%XAMPP_PATH%" (
        echo [X] La ruta especificada no existe.
        echo Instalación cancelada.
        pause
        exit /b 1
    )
)

echo.
echo [1/3] Verificando la base de datos...

REM Crea un archivo SQL temporal para verificar si la base de datos existe
echo SET @dbname = 'bdagua2025'; > temp_check_db.sql
echo SELECT COUNT(*) FROM INFORMATION_SCHEMA.SCHEMATA WHERE SCHEMA_NAME = @dbname; >> temp_check_db.sql

REM Ejecuta la consulta SQL
"%XAMPP_PATH%\mysql\bin\mysql" -u root < temp_check_db.sql > db_check_result.txt

REM Verifica si la base de datos existe
findstr "1" db_check_result.txt > nul
if %errorlevel% equ 0 (
    echo [✓] Base de datos bdagua2025 encontrada.
) else (
    echo [!] Base de datos bdagua2025 no encontrada.
    echo [!] Creando base de datos...
    
    REM Crea un archivo SQL temporal para crear la base de datos
    echo CREATE DATABASE IF NOT EXISTS bdagua2025; > temp_create_db.sql
    
    REM Ejecuta la consulta SQL
    "%XAMPP_PATH%\mysql\bin\mysql" -u root < temp_create_db.sql
    
    echo [✓] Base de datos bdagua2025 creada correctamente.
)

REM Elimina archivos temporales
del temp_check_db.sql
del db_check_result.txt
if exist temp_create_db.sql del temp_create_db.sql

echo.
echo [2/3] Compilando la aplicación...
call mvn clean package
if %errorlevel% neq 0 (
    echo [X] Error al compilar la aplicación.
    echo Instalación cancelada.
    pause
    exit /b 1
)

echo.
echo [3/3] Creando acceso directo en el escritorio...
set SHORTCUT_PATH=%USERPROFILE%\Desktop\SysCobro.lnk
set SCRIPT_PATH=%~dp0iniciar_aplicacion.bat

REM Crea un script VBS temporal para generar el acceso directo
echo Set oWS = WScript.CreateObject("WScript.Shell") > CreateShortcut.vbs
echo sLinkFile = "%SHORTCUT_PATH%" >> CreateShortcut.vbs
echo Set oLink = oWS.CreateShortcut(sLinkFile) >> CreateShortcut.vbs
echo oLink.TargetPath = "%SCRIPT_PATH%" >> CreateShortcut.vbs
echo oLink.WorkingDirectory = "%~dp0" >> CreateShortcut.vbs
echo oLink.Description = "Sistema de Cobro" >> CreateShortcut.vbs
echo oLink.Save >> CreateShortcut.vbs

REM Ejecuta el script VBS
cscript //nologo CreateShortcut.vbs
del CreateShortcut.vbs

echo.
echo ===================================================
echo    INSTALACIÓN COMPLETADA
echo ===================================================
echo.
echo La aplicación SysCobro ha sido instalada correctamente.
echo Se ha creado un acceso directo en el escritorio.
echo.
echo Para iniciar la aplicación, haga doble clic en el acceso directo
echo o ejecute el archivo 'iniciar_aplicacion.bat'.
echo.
pause


