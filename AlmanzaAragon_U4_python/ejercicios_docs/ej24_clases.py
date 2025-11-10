"""
Se tiene almacenada la matriz M (50,5) la cuál contiene la información sobre las calificaciones de la materia de
Programación orientada a objetos . Elabore un programa que imprima:
a).- Cantidad de alumnos que aprobaron la materia.
B).- Cantidad de alumnos que tienen derecho a nivelación.
C).- El (o los) numero (s) de control de lo(s) alumno(s) que haya (n) obtenido la máxima calificación final.
"""

import random
import numpy as np
NUM_ALUMNOS = 50
NUM_EXAMENES = 5
NUM_CONTROL_INICIAL = 20230001
calificaciones = np.random.randint(0, 101, size=(NUM_ALUMNOS, NUM_EXAMENES))
numeros_control = np.array([NUM_CONTROL_INICIAL + i for i in range(NUM_ALUMNOS)])
print(numeros_control)
calificaciones_finales = calificaciones.mean(axis=1)

# a) Cantidad de alumnos que aprobaron la materia
alumnos_aprobados = np.sum(calificaciones_finales >= 60)
print(f"Cantidad de alumnos que aprobaron la materia: {alumnos_aprobados}")

# b) Cantidad de alumnos que tienen derecho a nivelación
alumnos_nivelacion = np.sum((calificaciones_finales < 60) & (calificaciones_finales >= 50))
print(f"Cantidad de alumnos que tienen derecho a nivelación: {alumnos_nivelacion}")

# c) El (o los) numero (s) de control de lo(s) alumno(s) que haya (n) obtenido la máxima calificación final
max_calificacion = calificaciones_finales.max()
alumnos_maxima_calificacion = []
alumnos_maxima_calificacion = numeros_control[calificaciones_finales == max_calificacion]
print(f"Numero(s) de control de lo(s) alumno(s) con la máxima calificación final: {alumnos_maxima_calificacion}")
