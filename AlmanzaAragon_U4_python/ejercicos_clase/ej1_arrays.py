"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Definicion, llenado e impresion de arrays
"""
import random
# Definicion de un array de 10 enteros
array_enteros = [0] * 10
# Llenado del array con numeros aleatorios entre 1 y 100
for i in range(len(array_enteros)):
    array_enteros[i] = random.randint(1, 100)

# Impresion del array
print("Array de enteros:")
for numero in array_enteros:
    print(numero)