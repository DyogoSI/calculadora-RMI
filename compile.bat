@echo off
echo ===== Compilando Calculadora RMI =====

if not exist bin mkdir bin

javac -d bin -sourcepath src src\br\edu\ifsuldeminas\mch\sd\rmi\remote\Operations.java ^
      src\br\edu\ifsuldeminas\mch\sd\rmi\server\Calculator.java ^
      src\br\edu\ifsuldeminas\mch\sd\rmi\server\Server.java ^
      src\br\edu\ifsuldeminas\mch\sd\rmi\client\CalculatorGUI.java

if %ERRORLEVEL% == 0 (
    echo.
    echo Compilacao concluida com sucesso!
    echo.
    echo Para executar:
    echo   1. Em um terminal:  run_server.bat
    echo   2. Em outro terminal: run_client.bat
) else (
    echo Erro na compilacao.
)
pause
