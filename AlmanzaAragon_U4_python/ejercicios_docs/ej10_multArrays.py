"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elabore un programa que lea dos vectores A y B de 20 elementos cada uno y multiplique el primer elemento de
A con el ultimo elemento de B y luego el segundo elemento de A por el diecinueveavo elemento de B y así
sucesivamente hasta llegar al veinteavo elemento de A por el primer elemento de B. El resultado de la
multiplicación almacenarlo en un vector C. Imprimir el vector C.
"""

import numpy as np

A = np.random.randint(1, 100, size=20)
B = np.random.randint(1, 100, size=20)
C = np.zeros(20)

C = np.multiply(A, B[::-1])

print("Vector A:")
print(A)
print("Vector B:")
print(B)
print("Vector C (resultado):")
print(C)