@echo off
echo ===================================================
echo   Mengompilasi dan Mengupdate JAR Aplikasi PKKP
echo ===================================================

:: 1. Tentukan path compiler dan jar tool
set "JAVAC_PATH=C:\Program Files\Apache NetBeans\jdk\bin\javac.exe"
set "JAR_PATH=C:\Program Files\Apache NetBeans\jdk\bin\jar.exe"

:: Gunakan standard commands jika NetBeans JDK tidak terinstall di path default
if not exist "%JAVAC_PATH%" set "JAVAC_PATH=javac"
if not exist "%JAR_PATH%" set "JAR_PATH=jar"

echo [+] Membersihkan build lama...
if exist build rmdir /s /q build
mkdir build\classes

echo [+] Mengompilasi source code Java (Target: Java 8)...
"%JAVAC_PATH%" --release 8 -encoding UTF-8 -cp "lib\mysql-connector-java.jar;lib\flatlaf-3.5.1.jar" -d build\classes src\pkkp\config\DBConnection.java src\pkkp\view\LoginView.java src\pkkp\view\BackupView.java src\pkkp\view\UserView.java src\pkkp\view\WilayahView.java src\pkkp\view\PesertaView.java src\pkkp\view\SeleksiAdministrasiView.java src\pkkp\view\PenilaianView.java src\pkkp\view\LaporanView.java src\pkkp\view\DashboardView.java src\pkkp\view\MainMenuView.java src\pkkp\Main.java

if %ERRORLEVEL% neq 0 (
    echo [ERROR] Kompilasi gagal! Silakan periksa kode Anda.
    pause
    exit /b %ERRORLEVEL%
)

echo [+] Membuat folder dist dan menyalin libraries...
if not exist dist mkdir dist
if not exist dist\lib mkdir dist\lib
copy /y lib\* dist\lib\ >nul

echo [+] Membuat file JAR (dist\ProyekAkhirPBO.jar)...
"%JAR_PATH%" cfm dist\ProyekAkhirPBO.jar manifest.mf -C build\classes .

if %ERRORLEVEL% neq 0 (
    echo [ERROR] Gagal membuat file JAR!
    pause
    exit /b %ERRORLEVEL%
)

echo ===================================================
echo   SUKSES! JAR terupdate di dist\ProyekAkhirPBO.jar
echo ===================================================
pause
