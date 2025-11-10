"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que almacene números en una matriz de 5 * 6. Imprimir la suma de los números
 * almacenados en la matriz.
"""

import numpy as np
RENGLONES = 5
COLUMNAS = 6
matriz = np.random.randint(1, 100, size=(RENGLONES, COLUMNAS))
suma_total = np.sum(matriz)
print("Matriz:")
print(matriz)
print(f"La suma de todos los valores de la matriz es: {suma_total}")