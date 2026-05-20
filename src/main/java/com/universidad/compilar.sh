#!/bin/bash
# ============================================================
# Compilar y ejecutar el proyecto
# Uso: bash compilar.sh
# ============================================================
echo "Limpiando..."
rm -rf bin && mkdir -p bin

echo "Compilando..."
find src/main/java -name "*.java" | xargs javac -d bin -encoding UTF-8

if [ $? -eq 0 ]; then
    echo "Compilacion exitosa. Ejecutando..."
    echo "--------------------------------------------"
    java -cp bin com.universidad.Main
else
    echo "ERROR. Revisa los mensajes de arriba."
fi
