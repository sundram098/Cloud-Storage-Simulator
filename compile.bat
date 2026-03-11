@echo off
echo Compiling Cloud Storage Application...
cd src
javac CloudSimulationApp.java models/*.java managers/*.java gui/*.java

if %errorlevel% equ 0 (
    echo Compilation successful!
) else (
    echo Compilation failed!
)
pause
