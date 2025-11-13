#Script para iniciar el servidor
#uso: .\start.ps1
#Ejecua desde la raíz monorepo

Write-Host "iniciando Servidor FastAPI" -ForegroundColor Green
Write-Host "Servidor: http://127.0.1:8000"
ForegroundColor Cyan
Write-Host "Docs: http://127.0.1:8000/docs"
ForegroundColor Cyan
Write-Host ""

#ir a a la carpeta backend ejecutar
Set-Location "$PSScriptRoot\backend"
& ".\venv\Script\python.exe" -m uvicorn main:app --reload --host 127.0.0.1 port 8000