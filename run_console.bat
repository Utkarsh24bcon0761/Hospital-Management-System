@echo off
title Hospital Management System - Interactive Console
cd /d "%~dp0"
echo =========================================================
echo   Starting Hospital Management System (Console Mode)
echo =========================================================
java -cp bin hospital.Main --console
pause
