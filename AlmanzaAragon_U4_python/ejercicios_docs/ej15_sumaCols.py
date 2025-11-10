"""
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Elaborar un programa que llene una matriz de 20 * 20. Sumar las
 *         columnas e imprimir que columna tuvo
 *         la máxima suma y la suma de esa columna.
"""

import numpy as np
RENGLONES = 20
COLUMNAS = 20
matriz = np.random.randint(1, 101, size=(RENGLONES, COLUMNAS))

suma_columnas = np.sum(matriz, axis=0)
columna_max_suma = np.argmax(suma_columnas)
print(f"La columna con la máxima suma es la columna {columna_max_suma} con una suma de {suma_columnas[columna_max_suma]}.")