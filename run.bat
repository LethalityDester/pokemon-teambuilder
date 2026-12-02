@echo off
chcp 65001 >nul
cd /d "%~dp0"
echo Compilando Pokemon Teambuilder (Java 21)...
if not exist out mkdir out
powershell -NoProfile -Command "$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }; & javac -encoding UTF-8 -d out $files; exit $LASTEXITCODE"
if errorlevel 1 (
    echo Error de compilacion.
    pause
    exit /b 1
)
echo Iniciando servidor en http://localhost:8080 ...
start "" http://localhost:8080
java -Dfile.encoding=UTF-8 -cp out com.teambuilder.Main 8080
