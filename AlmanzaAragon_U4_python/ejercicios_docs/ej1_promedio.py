"""
 * @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         Calcular el promedio de 50 valores almacenados en un vector.
 *         Determinar además cuantos son mayores que el promedio, imprimir el
 *         promedio, el número de datos mayores que el promedio y una lista de
 *         valores mayores que el promedio.
"""
import numpy as np
NUM_ELEMENTOS = 50
nums = np.random.randint(1, 100, size=NUM_ELEMENTOS)
suma = 0
for i in range(NUM_ELEMENTOS):
    suma += nums[i]
promedio = suma / NUM_ELEMENTOS
contador_mayores = 0
valores_mayores = []
for i in range(NUM_ELEMENTOS):
    if nums[i] > promedio:
        contador_mayores += 1
        valores_mayores.append(nums[i])
print(f"Promedio: {promedio}")
print(f"Número de datos mayores que el promedio: {contador_mayores}")

print("Valores mayores que el promedio:")
for valor in valores_mayores:
    print(f"{valor}", end=", ")