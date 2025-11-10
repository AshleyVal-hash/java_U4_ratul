"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Enunciado del problema
Ventas de una empresa con múltiples vendedores y sucursales
Una empresa desea registrar las ventas trimestrales de sus vendedores en distintas sucursales.
Se tiene la siguiente información:
•	Hay 4 vendedores.
•	La empresa tiene 3 sucursales (numeradas del 1 al 3).
•	Cada año se divide en 4 trimestres (T1, T2, T3, T4).
El programa debe:
1.	Almacenar las ventas en un arreglo tridimensional ventas[vendedor][sucursal][trimestre].
o	Las ventas pueden ser generadas aleatoriamente entre 10,000 y 100,000.
2.	Mostrar todas las ventas organizadas por vendedor y sucursal.
3.	Calcular y mostrar:
o	🔹 Las ventas totales por vendedor (sumando todas las sucursales y trimestres).
o	🔹 Las ventas totales por sucursal (sumando todos los vendedores y trimestres).
o	🔹 Las ventas totales de toda la empresa.
4.	Mostrar qué vendedor tuvo la mayor venta individual y en qué sucursal y trimestre ocurrió
"""

import numpy as np
import random as rnd

NUM_VENDEDORES = 4
NUM_SUCURSALES = 3
NUM_TRIMESTRES = 4

# 1. Almacenar las ventas en un arreglo tridimensional ventas[vendedor][sucursal][trimestre].
ventas = np.random.randint(10000, 100001, size=(NUM_VENDEDORES, NUM_SUCURSALES, NUM_TRIMESTRES))
# 2. Mostrar todas las ventas organizadas por vendedor y sucursal.
for vendedor in range(NUM_VENDEDORES):
    print(f"\nVentas del Vendedor {vendedor + 1}:")
    for sucursal in range(NUM_SUCURSALES):
        print(f"  Sucursal {sucursal + 1}: ", end="")
        print()
        for trimestre in range(NUM_TRIMESTRES):
            print(f"T{trimestre + 1}: ${ventas[vendedor][sucursal][trimestre]:,} ", end="")
            print()
        print()

# 3. Calcular y mostrar:
# o	🔹 Las ventas totales por vendedor (sumando todas las sucursales y trimestres).
for vendedor in range(NUM_VENDEDORES):
    total_vendedor = np.sum(ventas[vendedor])
    print(f"Ventas totales del Vendedor {vendedor + 1}: ${total_vendedor:,}")
print()


# o	🔹 Las ventas totales por sucursal (sumando todos los vendedores y trimestres).
for sucursal in range(NUM_SUCURSALES):
    total_sucursal = np.sum(ventas[:, sucursal])
    print(f"Ventas totales de la Sucursal {sucursal + 1}: ${total_sucursal:,}")

print()
# o	🔹 Las ventas totales de toda la empresa.
total_empresa = np.sum(ventas)
print(f"Ventas totales de la Empresa: ${total_empresa:,}")
print()

# 4. Mostrar qué vendedor tuvo la mayor venta individual y en qué sucursal y trimestre ocurrió
indice_max = np.unravel_index(np.argmax(ventas), ventas.shape)
vendedor_max, sucursal_max, trimestre_max = indice_max
print(f"El Vendedor {vendedor_max + 1} tuvo la mayor venta individual: ${ventas[indice_max]:,} "
      f"en la Sucursal {sucursal_max + 1}, Trimestre {trimestre_max + 1}.")