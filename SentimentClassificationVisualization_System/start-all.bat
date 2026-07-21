@echo off
cd /d %~dp0
start "public-opinion-backend" cmd /k start-backend.bat
start "public-opinion-frontend" cmd /k start-frontend.bat
