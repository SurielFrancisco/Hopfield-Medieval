# Medieval figures

Red de Hopfield que memoriza cuatro figuras medievales de 10x10 píxeles (espada, castillo, escudo y corona) y recupera una de ellas a partir de una versión con ruido.

## Dataset

Archivos en `dataset/`, cada uno con 10 filas de 10 valores (1 = negro, 0 = blanco):

- `sword.txt`
- `castle.txt`
- `shield.txt`
- `crown.txt`
- `input.txt`: figura con ruido que la red intenta recuperar

## Uso

Desde la carpeta del proyecto:

```
javac RedHopFieldShapes.java
java RedHopFieldShapes
```

El programa imprime la matriz de pesos, el estado de cada iteración y la figura recuperada.

Para probar otra entrada, edita `dataset/input.txt`.
