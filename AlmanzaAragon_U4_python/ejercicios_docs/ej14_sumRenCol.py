"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 *  Elaborar un programa que llene una matriz de 7 * 7. Calcular la suma de cada renglón y almacenarla 
 * en un vector, la suma de cada columna y almacenarla en otro vector.
    *  Imprimir los dos vectores resultantes.
"""

import numpy as np
RENGLONES = 7
COLUMNAS = 7
matriz = np.random.randint(1, 100, size=(RENGLONES, COLUMNAS))
suma_renglones = np.sum(matriz, axis=1)
suma_columnas = np.sum(matriz, axis=0)
print("Matriz:")
print(matriz)

print("Vector de suma de renglones:")
for i, suma in enumerate(suma_renglones):
    print(f"Renglón {i + 1}: {suma}")
print("\nVector de suma de columnas:")
for i, suma in enumerate(suma_columnas):
    print(f"Columna {i + 1}: {suma}")