@echo off
title Hospital Management System - Swing GUI
cd /d "%~dp0"
echo ===================================================
echo   Starting Hospital Management System (Swing GUI)
echo ===================================================
java -cp bin hospital.Main --gui
pause
