@echo off
chcp 65001 > nul
echo Dang bien dich chuong trinh...
if not exist out mkdir out
javac -encoding UTF-8 -d out src\com\qlns\Main.java src\com\qlns\model\*.java src\com\qlns\data\*.java src\com\qlns\ui\*.java
if errorlevel 1 (
    echo Bien dich that bai. Kiem tra da cai JDK hay chua.
    pause
    exit /b 1
)
echo Dang chay chuong trinh...
java -cp out com.qlns.Main
pause
