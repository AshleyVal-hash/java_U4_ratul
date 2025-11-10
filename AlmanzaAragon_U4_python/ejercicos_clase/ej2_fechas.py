"""
 * @author Raul Santiago Almanza Aragón
 * Propiedad de Santiago Ratul <3
 * Diseñe un programa que imprima la fecha en palabras a partir de la representación siguiente:
S,DD,MM,AAAA en donde:
S = Día de la semana, 1 a 7 (1=lunes; 2=martes; etc)
DD = Día del mes, 1 a 30 o 31, según el mes. Fijar el mes de febrero con 28 días.
AAAA = El año.
"""

def fecha_en_palabras(fecha):
    dias_semana = {
        1: "lunes",
        2: "martes",
        3: "miércoles",
        4: "jueves",
        5: "viernes",
        6: "sábado",
        7: "domingo"
    }

    meses = {
        1: "enero",
        2: "febrero",
        3: "marzo",
        4: "abril",
        5: "mayo",
        6: "junio",
        7: "julio",
        8: "agosto",
        9: "septiembre",
        10: "octubre",
        11: "noviembre",
        12: "diciembre"
    }

    try:
        S, DD, MM, AAAA = map(int, fecha.split(','))
        
        if S not in dias_semana:
            return "Error: El día de la semana debe estar entre 1 y 7."
        
        if MM not in meses:
            return "Error: El mes debe estar entre 1 y 12."
        
        if DD < 1 or DD > 31:
            return "Error: El día del mes debe estar entre 1 y 31."
        
        # Validar días según el mes
        if MM == 2 and DD > 28:
            return "Error: Febrero no puede tener más de 28 días."
        elif MM in [4, 6, 9, 11] and DD > 30:
            return f"Error: El mes {meses[MM]} no puede tener más de 30 días."

        dia_semana = dias_semana[S]
        mes = meses[MM]

        return f"{dia_semana}, {DD} de {mes} de {AAAA}"

    except ValueError:
        return "Error: Formato de fecha incorrecto. Use S,DD,MM,AAAA."

input_fecha = input("Ingrese la fecha en formato S,DD,MM,AAAA: ")
resultado = fecha_en_palabras(input_fecha)
print(resultado)