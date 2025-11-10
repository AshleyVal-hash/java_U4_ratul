"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * propiedades de listas en Python
"""
# Definicion de una lista de enteros
lista_enteros = [10, 20, 30, 40, 50]
# Impresion de la lista original
print("Lista original:")
for numero in lista_enteros:
    print(numero)
# Agregar un elemento al final de la lista
lista_enteros.append(60)
print("\nLista despues de agregar un elemento (60):")
for numero in lista_enteros:
    print(numero)
# Eliminar un elemento de la lista
lista_enteros.remove(30)
print("\nLista despues de eliminar un elemento (30):")
for numero in lista_enteros:
    print(numero)
# Acceder a un elemento por su indice
print("\nElemento en el indice 2:", lista_enteros[2])
# Modificar un elemento en un indice especifico
lista_enteros[1] = 25
print("\nLista despues de modificar el elemento en el indice 1 (25):")
for numero in lista_enteros:
    print(numero)
# Longitud de la lista
print("\nLongitud de la lista:", len(lista_enteros))

# Ordenar la lista
lista_enteros.sort()
print("\nLista ordenada:")
for numero in lista_enteros:
    print(numero)

# Invertir la lista
lista_enteros.reverse()
print("\nLista invertida:")
for numero in lista_enteros:
    print(numero)
# Verificar si un elemento esta en la lista
elemento_a_buscar = 40
if elemento_a_buscar in lista_enteros:
    print(f"\nEl elemento {elemento_a_buscar} esta en la lista.")
else:
    print(f"\nEl elemento {elemento_a_buscar} no esta en la lista.")
# Limpiar la lista
lista_enteros.clear()
print("\nLista despues de limpiarla:", lista_enteros)

