@echo off
REM Build script untuk project ASD - Presentasi & UAS
REM Jalankan dari root folder: Kelompok-4-ASD\build.bat

echo ==========================================
echo   BUILD PROJECT ASD - Kelompok 4
echo ==========================================
echo.

REM ----- Presentasi -----
echo [1/2] Building Presentasi/Java Code...
cd Presentasi\Java Code
if not exist bin mkdir bin
javac -d bin src\*.java
if %errorlevel% neq 0 (
    echo ERROR: Compile Presentasi gagal!
    exit /b 1
)
echo Presentasi OK
cd ..\..
echo.

REM ----- UAS -----
echo [2/2] Building UAS...
cd UAS
if not exist bin mkdir bin
javac -d bin src\*.java
if %errorlevel% neq 0 (
    echo ERROR: Compile UAS gagal!
    exit /b 1
)
echo UAS OK
cd ..
echo.

echo ==========================================
echo   BUILD SELESAI - Semua project OK
echo ==========================================