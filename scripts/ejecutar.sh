#!/usr/bin/env bash
set -euo pipefail
raiz=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)
cat <<'MENU'
==========================================
  GUÍA DE PRÁCTICA 06 - TECNOLOGÍA OBJETO
==========================================

1. Ejercicio 1 - MVC
2. Ejercicio 2 - Parte A.1 - Observer
3. Ejercicio 2 - Parte A.2 - Strategy
4. Ejercicio 2 - Parte A.3 - Command
5. Ejercicio 2 - Parte B - Integración
0. Salir
MENU
read -r -p 'Selecciona una opción: ' opcion
case "$opcion" in
    0) exit 0 ;;
    1) paquete=mvc ;;
    2) paquete=observador ;;
    3) paquete=estrategia ;;
    4) paquete=comando ;;
    5) paquete=integracion ;;
    *) printf 'Opción inválida.\n' >&2; exit 1 ;;
esac
if [[ ! -f "$raiz/build/$paquete/$paquete/Main.class" ]]; then
    "$raiz/scripts/compilar.sh"
fi
exec java -cp "$raiz/build/$paquete" "$paquete.Main"
