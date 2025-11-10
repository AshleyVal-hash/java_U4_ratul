"""
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Llenar un vector de 20 elementos, imprimir la posición y el valor del
 *         elemento mayor almacenado en el vector. Suponga que todos los
 *         elementos del vector son diferentes.
"""

import numpy as np
TAMANO = 20
vector = np.random.randint(1, 100, size=TAMANO)
mayor_valor = -1
for i in range(TAMANO):
    print(f"vector[{i}] = {vector[i]}")
    if vector[i] > mayor_valor:
        mayor_valor = vector[i]
        posicion = i
print(f"El mayor valor es {mayor_valor} y se encuentra en la posición {posicion}.")