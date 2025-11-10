"""
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que llene una matriz de 5 * 6 y que imprima
 *         cuantos de los números almacenados son ceros, cuantos son positivos y
 *         cuantos son negativos.
"""

import random
import numpy as np
NUM_FILAS = 5
NUM_COLUMNAS = 6
matriz = np.random.randint(-10, 11, size=(NUM_FILAS, NUM_COLUMNAS))
ceros = np.sum(matriz == 0)
positivos = np.sum(matriz > 0)
negativos = np.sum(matriz < 0)
print(f"Números ceros: {ceros}")
print(f"Números positivos: {positivos}")
print(f"Números negativos: {negativos}")