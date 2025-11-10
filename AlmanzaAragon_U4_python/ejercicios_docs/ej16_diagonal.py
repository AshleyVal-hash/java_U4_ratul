"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que llene una matriz de 5 * 5 y que almacene la diagonal principal en un vector. Imprimir
 *  el vector resultante.
"""

import numpy as np
RENGLONES = 5
COLUMNAS = 5
matriz = np.random.randint(1, 100, size=(RENGLONES, COLUMNAS))
vector_diagonal = np.diagonal(matriz)
print("Matriz:")
print(matriz)
print("Vector diagonal principal:")
for elemento in vector_diagonal:
    print(f"{elemento}", end=",")