@echo off
echo Compiling Cloud Storage Application...
cd src
javac CloudSimulationApp.java models/*.java managers/*.java gui/*.java

if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Running Cloud Storage Application...
    java CloudSimulationApp
) else (
    echo Compilation failed!
    pause
)
