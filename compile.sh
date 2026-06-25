#!/bin/bash
echo "===== Compilando Calculadora RMI ====="
mkdir -p bin
javac -d bin -sourcepath src \
  src/br/edu/ifsuldeminas/mch/sd/rmi/remote/Operations.java \
  src/br/edu/ifsuldeminas/mch/sd/rmi/server/Calculator.java \
  src/br/edu/ifsuldeminas/mch/sd/rmi/server/Server.java \
  src/br/edu/ifsuldeminas/mch/sd/rmi/client/CalculatorGUI.java

if [ $? -eq 0 ]; then
  echo ""
  echo "Compilação concluída com sucesso!"
  echo "  Terminal 1: ./run_server.sh"
  echo "  Terminal 2: ./run_client.sh"
else
  echo "Erro na compilação."
fi
