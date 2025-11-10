frecuencias = {}

txt = "python es divertido y PythON es poderoso"

txt = txt.lower()

for pal in txt.split():
    frecuencias[pal] = frecuencias.get(pal, 0) + 1


print(frecuencias)
