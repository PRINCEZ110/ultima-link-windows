@echo off
setlocal
cd /d "%~dp0"
if exist ".venv\Scripts\python.exe" goto venv
where py >nul 2>nul
if not errorlevel 1 goto py
python main.py %*
exit /b %errorlevel%
:venv
".venv\Scripts\python.exe" main.py %*
exit /b %errorlevel%
:py
py -3 main.py %*
exit /b %errorlevel%
