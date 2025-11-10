"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 *  Llenar dos vectores A y B de 45 elementos cada uno, sumar el elemento uno del vector A con el elemento uno del vector B y así sucesivamente hasta 45, almacenar el resultado en un vector C, e imprimir el vector resultante. 
"""

import numpy as np
A = np.random.randint(1, 100, size=45)
B = np.random.randint(1, 100, size=45)
C = A + B
print("Vector A:")
for index, num in enumerate(A):
    print(f"A[{index}] = {num}")
print("Vector B:")
for index, num in enumerate(B):
    print(f"B[{index}] = {num}")
print("Vector C (resultado de la suma):")
for index, num in enumerate(C):
    print(f"C[{index}] = {num}")