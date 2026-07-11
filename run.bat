@echo off
echo Menjalankan Aplikasi PKKP Jawa Tengah...
if exist "C:\Program Files\Apache NetBeans\jdk\bin\java.exe" (
    "C:\Program Files\Apache NetBeans\jdk\bin\java.exe" -cp "build/classes;lib/mysql-connector-java.jar;lib/flatlaf-3.5.1.jar" pkkp.Main
) else (
    java -cp "build/classes;lib/mysql-connector-java.jar;lib/flatlaf-3.5.1.jar" pkkp.Main
)
pause
