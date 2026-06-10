# SUDOMBIA — Entrega 2 (Semana 5)

**Proyecto:** SUDOMBIA: Un Sudoku por Colombia
**Curso:** Paradigmas de Programación — Politécnico Grancolombiano
**Grupo 14:** Santiago Rueda Jaimes · Ángel David Meza · Jelin Arévalo

Esta entrega contiene el **código fuente de las clases del modelo** (las que
concentran la lógica de negocio), sus **pruebas unitarias en JUnit** y la
**documentación Javadoc** generada, según lo solicitado para la Entrega 2.

---

## ¿Qué incluye esta entrega?

| Requisito de la Entrega 2 | Dónde está |
|---|---|
| Código fuente de las clases del modelo | `src/main/java/co/edu/poligran/sudombia/model/` |
| Pruebas unitarias en JUnit | `src/test/java/co/edu/poligran/sudombia/model/` |
| Comentarios Javadoc en cada miembro de las clases | en todos los archivos `.java` del modelo |
| Archivos Javadoc generados | `docs/javadoc/` (abrir `index.html`) |

### Clases del modelo (lógica de negocio)

- **`SudokuBoard`** — gestiona la cuadrícula 9×9: validación de jugadas, detección de conflictos, sistema de pistas y verificación de victoria.
- **`SudokuGenerator`** — genera tableros válidos con solución única (backtracking + verificación de unicidad).
- **`Difficulty`** — enumeración de niveles (Fácil, Media, Difícil, Experto) y su número de pistas.
- **`Player`** — progreso del jugador: ecosistemas completados, desbloqueo secuencial y bitácora.
- **`Ecosystem`** — datos del ecosistema, piezas del rompecabezas y completitud.
- **`PuzzlePiece`** — pieza individual del rompecabezas fotográfico.
- **`Sticker`** — sticker coleccionable con datos educativos.
- **`Logbook`** — bitácora del jugador (almacena stickers sin duplicados).

> Las clases `GameApp` y `GameController` son de **interfaz/control (JavaFX)** y
> **no** hacen parte de esta entrega, ya que no contienen lógica de negocio.

---

## Pruebas unitarias

Se incluyen **47 pruebas** distribuidas en 6 clases de test. Cubren validación de
jugadas, conflictos, pistas, generación de tableros válidos y únicos, progreso de
ecosistemas, desbloqueo y la bitácora.

> Las pruebas están escritas en **JUnit 4** (`org.junit.Test`). Si tu docente
> exige JUnit 5, la conversión es directa (cambian principalmente los `import` y
> las anotaciones); avísanos y se ajusta.

---

## Cómo compilar, probar y generar el Javadoc

### Opción A — Con Maven (recomendada, funciona en cualquier IDE)

```bash
mvn test                 # compila y ejecuta las pruebas unitarias
mvn javadoc:javadoc      # regenera el Javadoc en target/site/apidocs
```

### Opción B — Con NetBeans / IntelliJ / Eclipse

1. Abre el proyecto (si es Maven, el IDE detecta el `pom.xml` automáticamente).
2. Clic derecho sobre el proyecto → **Test** para ejecutar las pruebas.
3. Para el Javadoc: menú **Run → Generate Javadoc** (NetBeans) o equivalente.

### Opción C — Por línea de comandos (sin Maven)

```bash
# 1) Compilar el modelo
javac -d build/classes -encoding UTF-8 src/main/java/co/edu/poligran/sudombia/model/*.java

# 2) Compilar y ejecutar las pruebas (requiere junit-4.13.2.jar y hamcrest-core)
javac -cp junit-4.13.2.jar:build/classes -d build/test-classes -encoding UTF-8 \
    src/test/java/co/edu/poligran/sudombia/model/*.java
java -cp junit-4.13.2.jar:hamcrest-core-1.3.jar:build/classes:build/test-classes \
    org.junit.runner.JUnitCore co.edu.poligran.sudombia.model.SudokuBoardTest

# 3) Generar el Javadoc
javadoc -d docs/javadoc -encoding UTF-8 -charset UTF-8 \
    -sourcepath src/main/java -subpackages co.edu.poligran.sudombia.model
```

---

## Estructura del proyecto

```
SUDOMBIA-Entrega2/
├── pom.xml
├── README.md
├── docs/
│   └── javadoc/            <- documentación Javadoc generada (abrir index.html)
└── src/
    ├── main/java/co/edu/poligran/sudombia/model/
    │   ├── Difficulty.java
    │   ├── SudokuBoard.java
    │   ├── SudokuGenerator.java
    │   ├── Player.java
    │   ├── Ecosystem.java
    │   ├── PuzzlePiece.java
    │   ├── Sticker.java
    │   └── Logbook.java
    └── test/java/co/edu/poligran/sudombia/model/
        ├── SudokuBoardTest.java
        ├── SudokuGeneratorTest.java
        ├── DifficultyAndPieceTest.java
        ├── LogbookTest.java
        ├── EcosystemTest.java
        └── PlayerTest.java
```
