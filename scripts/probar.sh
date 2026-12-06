#!/usr/bin/env bash
set -euo pipefail
raiz=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
"$raiz/scripts/compilar.sh"
paquetes=(mvc observador estrategia comando integracion)
pruebas=(Mvc Observer Strategy Command Integracion)
for indice in "${!paquetes[@]}"; do
    destino="$raiz/build/${paquetes[indice]}"
    prueba="Prueba${pruebas[indice]}"
    javac --release 17 -encoding UTF-8 -cp "$destino" -d "$destino" \
        "$raiz/pruebas/Verificar.java" "$raiz/pruebas/$prueba.java"
    java -Djava.awt.headless=true -cp "$destino" "$prueba"
done
