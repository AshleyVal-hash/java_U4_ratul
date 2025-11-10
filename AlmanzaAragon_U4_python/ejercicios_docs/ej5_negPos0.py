"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Almacenar 300 números en un vector, imprimir cuantos son ceros, cuantos son negativos, cuantos positivos. Imprimir además la suma de los negativos y la suma de los positivos. 
"""

import numpy as np

array = np.random.randint(-100, 100, size=300)
ceros = np.sum(array == 0)
positivos = np.sum(array > 0)
negativos = np.sum(array < 0)
suma_positivos = np.sum(array[array > 0])
suma_negativos = np.sum(array[array < 0])   
print(f"Números ceros: {ceros}")
print(f"Números positivos: {positivos}")
print(f"Números negativos: {negativos}")
print(f"Suma de positivos: {suma_positivos}")
print(f"Suma de negativos: {suma_negativos}")
