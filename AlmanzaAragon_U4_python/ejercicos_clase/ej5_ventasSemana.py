ventas = [
    [100, 120, 130, 90, 150, 80, 70],   # Semana 1
    [200, 220, 180, 210, 190, 205, 230],# Semana 2
    [300, 310, 290, 305, 315, 300, 295] # Semana 3
]

for i, semana in enumerate(ventas):
    promedio = sum(semana) / len(semana)
    print(f"Promedio de ventas semana {i+1}: {promedio:.2f}")