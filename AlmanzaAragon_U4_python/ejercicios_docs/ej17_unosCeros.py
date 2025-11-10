"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que llene una matriz de 10 * 10 y que almacene en la diagonal principal unos y 
 * en las
 *  demás posiciones ceros.
"""

import numpy as np
RENGLONES = 10
COLUMNAS = 10
matriz = np.zeros((RENGLONES, COLUMNAS), dtype=int)
np.fill_diagonal(matriz, 1)
for fila in matriz:
    for elemento in fila:
        print(f"{elemento}", end=" ")
    print()