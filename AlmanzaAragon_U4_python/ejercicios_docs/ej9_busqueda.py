"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Elaborar un programa que lea un numero cualquiera y lo busque en el vector X, el cual tiene almacenados 80
elementos. Escribir la posición donde se encuentra almacenado el numero en el vector o el mensaje “NO” si no
lo encuentra. Búsqueda secuencial.
"""
import numpy as np
TAMANO_VECTOR = 80
vector_X = np.random.randint(1, 101, size=TAMANO_VECTOR)
numero_a_buscar = int(input("Ingrese un número a buscar en el vector: "))
posicion_encontrada = -1
for i in range(TAMANO_VECTOR):
    if vector_X[i] == numero_a_buscar:
        posicion_encontrada = i
        break


print("Vector X:")
for index, valor in enumerate(vector_X):
    print(f"X[{index}] = {valor}")

if posicion_encontrada != -1:
    print(f"El número {numero_a_buscar} se encuentra en la posición {posicion_encontrada} del vector.")
else:
    print(f"El número {numero_a_buscar} no se encuentra en el vector.")
