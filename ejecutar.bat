@echo off
cd /d "%~dp0"
echo Carpeta actual: %cd%
if not exist src\Main.java (
  echo.
  echo ERROR: aqui no esta la carpeta src. Copia este archivo a la carpeta que contiene src, lib y test.
  goto fin
)
if not exist out mkdir out
javac -encoding UTF-8 -sourcepath src -d out src\Main.java
if errorlevel 1 goto fin
java -Dfile.encoding=UTF-8 -cp "out;lib/*" Main
:fin
pause
