@echo off
REM Script para iniciar el servidor de desarollo
REM Se ejecuta desde la raiz del monorepo
REM Uso start.bat

echo
echo ========================================
echo Iniciando el servidor FastAPI
echo ========================================
echo .
echo Servidor: http://127.0.0.1:8000
echo Docs: http://127.0.0.1:8000/docs
echo .

cd /d "%~dp0backend"
.venv\Script\python.exe -m uvicorn main:app --reload --host 127.0.0.1 --port 8000