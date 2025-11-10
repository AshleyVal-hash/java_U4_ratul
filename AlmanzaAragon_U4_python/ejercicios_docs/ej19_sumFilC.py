"""
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que llene una matriz de 8 * 8, que almacene la
 *         suma de los renglones y la suma de las columnas en un vector.
 *         Imprimir el vector resultante.
"""
import random
import numpy as np
NUM_FILAS = 8
NUM_COLUMNAS = 8
matriz = np.random.randint(1, 101, size=(NUM_FILAS, NUM_COLUMNAS))
suma_renglones = np.sum(matriz, axis=1)
suma_columnas = np.sum(matriz, axis=0)
print("Matriz:")
print(matriz)
print("Suma de renglones:")
print(suma_renglones)
print("Suma de columnas:")
print(suma_columnas)
vector_resultante = np.concatenate((suma_renglones, suma_columnas))
print("Vector resultante:")
print(vector_resultante)