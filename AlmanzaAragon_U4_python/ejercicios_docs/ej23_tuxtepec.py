"""
* @author Raul Santiago Almanza Aragón
 *         Propiedad de Santiago Ratul <3
 *         El departamento de policía de la ciudad de Tuxtepec ha acumulado
 *         información referente a las infracciones de
 *         los límites de velocidad durante un determinado periodo de tiempo. El
 *         departamento
 * 
 *         ha dividido la ciudad en
 *         cuatro cuadrantes y desea realizar una estadística de las
 *         infracciones a los límites de velocidad en cada uno de
 *         ellos. Para cada infracción se ha preparado una tarjeta que contiene
 *         la siguiente información:
 * 
 * 
 *         - numero de registro del vehículo;
 *         - cuadrante en el que se produjo la infracción
 *         - limite de velocidad en milla por hora
 * 
 * 
 *         Elabore un programa para producir 2 informes; el 1o. Que contiene una
 *         lista de la multa de velocidad
 *         recolectadas, donde la multa se calcula como la suma del costo de la
 *         corte ($20,000) mas $ 1,250 por cada mph que
 *         exceda la velocidad limite. Prepare una tabla con los siguientes
 *         resultados:
 *         INFRACCIONES A LOS LIMITES DE VELOCIDAD
 * 
 * 
 *         |Registro del| |Velocidad| |Velocidad| |Multa|
 *         |vehículo| |registrada(MPH)| |limite|
 * 
 * 
 *         Este informe debe ser seguido de un segundo en el cual se proporcione
 *         un análisis de las infracciones por cuadrante.
 *         Para cada uno de los 4 cuadrantes mencionados, debe darse el numero
 *         de infracciones y la multa promedio.
"""

import random
NUM_INFRACCIONES = 100
CUADRANTES = 4
COSTO_BASE = 20000
MULTA_POR_MPH = 1250
infracciones = []
for _ in range(NUM_INFRACCIONES):
    registro_vehiculo = random.randint(1000, 9999)
    cuadrante = random.randint(1, CUADRANTES)
    limite_velocidad = random.randint(30, 70)
    velocidad_registrada = limite_velocidad + random.randint(0, 50)
    multa = COSTO_BASE + MULTA_POR_MPH * max(0, velocidad_registrada - limite_velocidad)
    infracciones.append((registro_vehiculo, velocidad_registrada, limite_velocidad, multa, cuadrante))
print("INFRACCIONES A LOS LIMITES DE VELOCIDAD")
print("|Registro del| |Velocidad| |Velocidad| |Multa|")
print("|vehículo| |registrada(MPH)| |limite|")
for infraccion in infracciones:
    print(f"|{infraccion[0]:<12}| |{infraccion[1]:<9}| |{infraccion[2]:<9}| |${infraccion[3]:<9}|")
cuadrante_stats = {i: {'count': 0, 'total_multa': 0} for i in range(1, CUADRANTES + 1)}
for infraccion in infracciones:
    cuadrante = infraccion[4]
    cuadrante_stats[cuadrante]['count'] += 1
    cuadrante_stats[cuadrante]['total_multa'] += infraccion[3]
print("\nANALISIS DE INFRACCIONES POR CUADRANTE")
print("|Cuadrante| |Numero de Infracciones| |Multa Promedio|")
for cuadrante, stats in cuadrante_stats.items():
    promedio_multa = stats['total_multa'] / stats['count'] if stats['count'] > 0 else 0
    print(f"|{cuadrante:<9}| |{stats['count']:<21}| |${promedio_multa:<14.2f}|")
