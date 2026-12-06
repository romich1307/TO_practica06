# Sistema de Gestión y Seguimiento de Tareas Colaborativas

**Universidad Nacional de San Agustín**  
Escuela Profesional de Ingeniería de Sistemas  
**Tecnología Objeto · Guía de Práctica 06**  
**Docente** Diego Alonso Iquira Becerra  
**Integrantes** Paola, Romina, León y José

El proyecto permite asignar responsables, definir prioridades y plazos, y seguir el estado de las tareas de un equipo universitario. Su objetivo es separar las responsabilidades con MVC, demostrar los patrones Observer, Strategy y Command por separado e integrarlos en una aplicación funcional.

## Requisitos y tecnologías

Arch Linux con Bash, un JDK 17 o superior y una sesión gráfica accesible a Java Swing. El código usa Java, POO, Swing, `LocalDate` y `ArrayList`. PlantUML es opcional y se usa para renderizar los diagramas. Las pruebas se ejecutan con Java estándar y sin sesión gráfica.

## Compilar, ejecutar y probar

Desde el directorio de trabajo en el que se creó el proyecto:

```bash
cd SistemaGestionTareasColaborativas
java -version
javac -version
./scripts/compilar.sh
./scripts/ejecutar.sh
./scripts/probar.sh
```

El menú permite elegir un ejercicio. Para abrir otro, vuelve a ejecutar el script. Los tres scripts pueden invocarse por su ruta absoluta desde cualquier directorio. La compilación genera una carpeta por ejercicio en `build/`. Cada aplicación tiene un `Main.java` y su propio classpath. Por ejemplo, tras compilar, se puede abrir la integración directamente:

```bash
java -cp build/integracion integracion.Main
```

## Estructura y ejercicios

| Carpeta | Ejercicio |
| --- | --- |
| `Ejercicio1-MVC/` | CRUD y validación con Modelo, Vista y Controlador |
| `Ejercicio2/ParteA/01-Observer/` | Suscripción a cambios de estado con aviso, historial y conteo |
| `Ejercicio2/ParteA/02-Strategy/` | Tres criterios de ordenamiento intercambiables |
| `Ejercicio2/ParteA/03-Command/` | Registro, modificación, eliminación y finalización mediante comandos |
| `Ejercicio2/ParteB-Integracion/` | CRUD, cambios de estado, orden persistente durante la sesión y seguimiento automático |
| `pruebas/` | Comprobaciones de la lógica de cada ejercicio |
| `scripts/` | Compilación, menú de ejecución y pruebas |

Consulta la [explicación de los ejercicios](documentacion/explicacion-ejercicios.md), la [guía de exposición](documentacion/guia-exposicion.md) y el [plan de evidencias](documentacion/evidencias.md). Los cinco diagramas están en [documentacion/diagramas](documentacion/diagramas/). Con PlantUML instalado, genera los SVG desde la raíz del proyecto:

```bash
plantuml -tsvg documentacion/diagramas/*.puml
```

## Alcance

Cada aplicación mantiene sus datos en memoria y restaura los ejemplos al iniciarse. Los responsables se ingresan como texto. El sistema funciona de forma local y las notificaciones aparecen en pantalla.
