"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Almacenar 150 números en un vector, almacenarlos en otro vector en orden inverso al vector original e imprimir el vector resultante. 
"""

import numpy as np

Array = np.random.randint(1, 1000, size=150)

Array_invertido = Array[::-1]

print("Vector original:")
for index, num in enumerate(Array):
    print(f"Array[{index}] = {num}")
print("\nVector invertido:")
for index, num in enumerate(Array_invertido):
    print(f"Array_invertido[{index}] = {num}")
