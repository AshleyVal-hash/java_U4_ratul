"""
* @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         El dueño de una cadena de tiendas de artículos deportivos desea
 *         controlar sus ventas por medio de una
 *         computadora . Los datos de entrada son :
 *         a) El numero de la tienda (1 a 50)
 *         b) Un numero que indica el deporte del articulo (1 a 20)
 *         c) El costo del articulo.
 *         Elaborar un programa que escriba al final del día lo siguiente
 *         1. Las ventas totales en el día para cada tienda
 *         2.Las ventas totales para cada uno de los deportes.
 *         3. Las ventas totales de todas las tiendas.
"""

import random
import numpy as np
NUM_TIENDAS = 50
NUM_DEPORTES = 20
ventas_tiendas = np.zeros(NUM_TIENDAS)
ventas_deportes = np.zeros(NUM_DEPORTES)
NUM_VENTAS = 200
for _ in range(NUM_VENTAS):
    tienda = random.randint(0, NUM_TIENDAS - 1)
    deporte = random.randint(0, NUM_DEPORTES - 1)
    costo_articulo = random.uniform(10.0, 500.0)
    ventas_tiendas[tienda] += costo_articulo
    ventas_deportes[deporte] += costo_articulo
print("Ventas totales por tienda:")
for i in range(NUM_TIENDAS):
    print(f"Tienda {i + 1}: ${ventas_tiendas[i]:.2f}")
print("\nVentas totales por deporte:")
for i in range(NUM_DEPORTES):
    print(f"Deporte {i + 1}: ${ventas_deportes[i]:.2f}")
print("\nVentas totales de todas las tiendas:")
print(f"Total: ${ventas_tiendas.sum():.2f}")