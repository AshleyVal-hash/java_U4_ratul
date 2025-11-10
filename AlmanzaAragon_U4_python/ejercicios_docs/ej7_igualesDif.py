"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Se tienen almacenados en la memoria dos vectores M y N de cien elementos cada uno. Hacer un programa que
escriba la palabra “Iguales” si ambos vectores son iguales y “Diferentes” si no lo son.
Serán iguales cuando en la misma posición de ambos vectores se tenga el mismo valor para todos los elementos.
"""

import numpy as np
TAMANO_VECTOR = 100
vector_M = np.random.randint(1, 1000, size=TAMANO_VECTOR)
vector_N = np.random.randint(1, 1000, size=TAMANO_VECTOR)

print("Vector M:")
for index, valor in enumerate(vector_M):
    print(f"M[{index}] = {valor}")

print("Vector N:")
for index, valor in enumerate(vector_N):
    print(f"N[{index}] = {valor}")

if np.array_equal(vector_M, vector_N):
    print("Iguales")
else:
    print("Diferentes")