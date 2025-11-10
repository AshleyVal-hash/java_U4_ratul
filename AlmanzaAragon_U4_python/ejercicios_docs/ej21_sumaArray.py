"""
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que escriba el numero del renglón cuya suma sea
 *         mayor que los demás renglones. Suponga que todos los renglones suman
 *         diferente cantidad.
"""

import random
import numpy as np
NUM_RENGLONES = 10
NUM_COLUMNAS = 5
matriz = np.random.randint(1, 101, size=(NUM_RENGLONES, NUM_COLUMNAS))
suma_mayor = -1
for i in range(NUM_RENGLONES):
    suma_fila = np.sum(matriz[i])
    if suma_fila > suma_mayor:
        suma_mayor = suma_fila
        renglon_mayor = i
print(f"El renglón con la suma mayor es el renglón {renglon_mayor + 1} con una suma de {suma_mayor}.")