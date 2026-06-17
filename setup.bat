@echo off
REM Quick Setup Script for NotificationPriority
REM This script helps set up the required org.json library

echo.
echo ============================================
echo NotificationPriority Project Setup
echo ============================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 11 or higher
    pause
    exit /b 1
)

echo [✓] Java is installed
echo.

REM Create lib directory
if not exist lib (
    echo [*] Creating lib directory...
    mkdir lib
    echo [✓] lib directory created
) else (
    echo [✓] lib directory already exists
)

echo.
echo ============================================
echo MANUAL STEP REQUIRED
echo ============================================
echo.
echo To complete setup, download the JSON library:
echo.
echo 1. Visit: https://mvnrepository.com/artifact/org.json/json
echo 2. Download: json-20231013.jar (or latest version)
echo 3. Place it in the "lib" folder of this project
echo.
echo Example:
echo   C:\AffordMed_Stage1\lib\json-20231013.jar
echo.
echo ============================================
echo.

pause
echo.
echo After downloading, you can compile with:
echo   javac -cp ".:lib/*" NotificationPriority.java
echo.
echo And run with:
echo   java -cp ".:lib/*" NotificationPriority
echo.
