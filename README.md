# Traffic Control Simulator

University OOP practical — a second-by-second traffic simulation on a network
of roads and intersections, with enforcement units that report offences.

The logic is implemented by the students; this project provides the structure
and declarations.

## Compile

```
javac -d out src/trafficsim/*.java
```

## Run

```
java -cp out trafficsim.Main
```

## Project layout

- `src/trafficsim/` — single package `trafficsim`, one top-level type per file.
- `out/` — compiled classes (ignored by git).
