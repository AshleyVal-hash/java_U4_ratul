"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Diseñe un algoritmo que almacene en un vector llamado FIB[100] los 100 primeros números de la serie
 *  fibonacci.
"""
FIB = [0, 1]
for i in range(2, 100):
    FIB.append(FIB[i-1] + FIB[i-2])
for index, num in enumerate(FIB):
    print(f"FIB[{index}] = {num}")