# Patrón Composite - Cálculo de Gasto Energético ⚡

Este proyecto es una implementación práctica en **Java** del **Patrón de Diseño Estructural Composite**, desarrollado para la asignatura de **Modelado y Diseño Avanzado de Software (MDAS)** en la Universidad de Córdoba.

## 📖 Descripción del Proyecto

El programa modela y calcula automáticamente el gasto energético o consumo eléctrico de todo un recinto académico. El uso del patrón Composite permite estructurar toda la jerarquía de un campus de manera recursiva, tratando tanto a los aparatos individuales como a las grandes infraestructuras mediante una interfaz uniforme (`Componente`).

La jerarquía implementada permite que:
- Al solicitar el gasto a un **Aparato** (Hoja), este devuelva su consumo base.
- Al solicitar el gasto a un **Laboratorio / Edificio / Campus** (Compuesto), este agregue y devuelva el total exacto de todos los objetos que tiene en su interior.

## 🏛️ Estructura de Clases

El patrón se estructura a través de 4 archivos clave que siguen fielmente la arquitectura Composite:

- **`Componente.java`** (`Component`): La interfaz común. Define el método abstracto `calcularGasto()`.
- **`AparatoElectrico.java`** (`Leaf`): El nodo terminal que no tiene hijos. Realiza el cálculo matemático directo (`consumo por hora * horas de uso`).
- **`Espacio.java`** (`Composite`): Un contenedor que puede albergar otros componentes (aparatos u otros espacios más pequeños). Delega el cálculo de gasto iterando sobre su lista de hijos.
- **`Main.java`** (`Client`): Es el encargado de construir el árbol (Campus -> Edificios -> Laboratorios -> PCs/Servidores) y pedir el resultado a la raíz para comprobar el funcionamiento de la estructura.

## 🚀 Uso y Ejecución

Para compilar y ejecutar el proyecto desde la terminal (estando en la raíz de la carpeta):

```bash
# Compilar todas las clases
javac src/*.java

# Ejecutar el programa
java -cp src Main
```

Al ejecutarlo, la salida por terminal generará un *Reporte de Gasto Energético* altamente estructurado para evidenciar la delegación del cálculo en cada nivel de abstracción.
