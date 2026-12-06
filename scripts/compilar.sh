#!/usr/bin/env bash
set -euo pipefail
raiz=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
ejercicios=('Ejercicio1-MVC' 'Ejercicio2/ParteA/01-Observer' 'Ejercicio2/ParteA/02-Strategy' 'Ejercicio2/ParteA/03-Command' 'Ejercicio2/ParteB-Integracion')
paquetes=(mvc observador estrategia comando integracion)
for indice in "${!ejercicios[@]}"; do
    destino="$raiz/build/${paquetes[indice]}"
    mkdir -p -- "$destino"
    mapfile -d '' -t fuentes < <(find "$raiz/${ejercicios[indice]}/src" -name '*.java' -print0)
    javac --release 17 -encoding UTF-8 -d "$destino" "${fuentes[@]}"
    printf 'Compilado %s\n' "${ejercicios[indice]}"
done
