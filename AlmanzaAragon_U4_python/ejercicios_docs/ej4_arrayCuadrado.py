"""
/**
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Almacenar 500 números en un vector, elevar al cuadrado cada valor almacenado en el vector, almacenar el resultado en otro vector. Imprimir el vector original y el vector resultante. 
"""
import numpy as np
Array = np.random.randint(1, 100, size=500)
Array_cuadrado = Array ** 2
print("Vector original:")
for index, num in enumerate(Array):
    print(f"Array[{index}] = {num}")
print("\nVector al cuadrado:")
for index, num in enumerate(Array_cuadrado):
    print(f"Array_cuadrado[{index}] = {num}")