"""
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que llene una matriz de 6 * 8 y que almacene
 *         toda la matriz en un vector.
 *         Imprimir el vector resultante.
"""
import random as rn
import numpy as np

RENGLONES = 6
COLS = 8

matriz = np.random.randint(1, 100, size=(RENGLONES, COLS))


vector = np.concatenate(matriz)



for v in vector:
    print(f"{v}", end=",")