"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Se tiene el vector A con 100 elementos almacenados. Elabore un programa que escriba “SI” si el vector esta
ordenado ascendentemente o “NO” si el vector no esta ordenado
"""

import numpy as np

TAMANO_VECTOR = 100
vector_A = np.random.randint(1, 1000, size=TAMANO_VECTOR)
vector_A.sort()  # Ordenar el vector para la prueba; eliminar esta línea para probar con un vector desordenado

print("Vector A:")
for index, valor in enumerate(vector_A):
    print(f"A[{index}] = {valor}")

esta_ordenado = True
for i in range(1, TAMANO_VECTOR):
    if vector_A[i] < vector_A[i - 1]:
        esta_ordenado = False
        break

if esta_ordenado:
    print("SI")
else:
    print("NO")

