@echo off
set "JAVAFX_LIB=C:\JavaFX\lib"

if not exist out mkdir out

echo Compiling...
javac --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -d out src/interfaces/*.java src/model/*.java src/service/*.java src/ui/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)

echo Running Career Path Recommendation System...
java --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -cp out ui.CareerPathApp
pause

