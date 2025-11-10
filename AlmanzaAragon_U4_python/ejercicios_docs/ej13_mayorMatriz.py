"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que llene una matriz de 10 * 10 y determine la posición [renglon ,columna] del 
 * numero mayor almacenado en la matriz. Los números son diferentes.
"""
import numpy as np
RENGLONES = 10
COLUMNAS = 10
matriz = np.random.randint(1, 100, size=(RENGLONES, COLUMNAS))
mayor_numero = -1

print("Matriz:")
print(matriz)
for i in range(RENGLONES):
    for j in range(COLUMNAS):
        if matriz[i][j] > mayor_numero:
            mayor_numero = matriz[i][j]
            posicion = (i, j)
print(f"El número mayor es {mayor_numero} en la posición {posicion}")