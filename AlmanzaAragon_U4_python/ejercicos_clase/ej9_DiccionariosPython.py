#Crear diccionario de personas

personas = {
    "nombre" : "ana",
    "edad" : 25,
    "ciudad" : "México",
}

estudiantes = {}

estudiantes["001"] = personas.copy()


print(personas["nombre"])
print(personas["edad"])

personas["edad"] = 29
personas["ciudad"] = "Guadalajara"
print("Edad nueva: ",personas.get("edad"))
print("Ciudad nueva: ",personas.get("ciudad"))

personas["profesion"] = "ingenieria"
print(personas)

del personas["ciudad"]
print("Eliminado ciudad: ",personas)
print(personas.pop("profesion"))
print("Eliminando profesion: ", personas)
personas.clear()
print(personas)

personas = {
    "nombre" : "juan",
    "edad" : 25,
    "ciudad" : "México",
}

estudiantes["002"] = personas

print("\nClaves del diccionario:")
for key in personas:
    print(f"{key}")

print("\nValores del diccionario: ")
for value in personas.values():
    print(f"{value}")


print("\nclave: valor")
for key, value in personas.items():
    print(f"{key}: {value}")

print("\n", estudiantes)
