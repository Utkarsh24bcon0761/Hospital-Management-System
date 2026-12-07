@echo off
title Hospital Management System - Automated Syllabus Verification
cd /d "%~dp0"
echo =========================================================
echo   Running BCO 035B Java Syllabus Verification Suite
echo =========================================================
java -cp bin hospital.Main --test
pause
