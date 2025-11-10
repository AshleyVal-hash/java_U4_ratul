#Llenar una matriz de n filas por n columnas

import random as rn

filas = 5
columnas = 3
matriz = []
for _ in range(filas):
    fila = []
    for _ in range(columnas):
        fila.append(rn.randint(1, 100))
    matriz.append(fila)

print("Matriz generada:")
for fila in matriz:
    for elemento in fila:
        print(f"{elemento: 20}", end=" ")
    print()

