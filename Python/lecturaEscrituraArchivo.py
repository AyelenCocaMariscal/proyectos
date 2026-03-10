'''
#lectura
archivo = open("datos.txt", "r")
contenido = archivo.read()
print(contenido)
archivo.close()
# Escritura
archivo = open("datos.txt", "w")
archivo.write("Hola, este es un archivo de texto.\n") 
//si el archivo no existe, se creará automáticamente. Si el archivo ya existe, su contenido se sobrescribirá. 
'''

#crear y utilizar módulos personalizados
# operaciones.py
def sumar(a, b):
    return a + b
def restar(a, b):
    return a - b
# utilidades.py
def imprimir_mensaje(mensaje):
    print(mensaje)
def obtener_nombre_usuario():
    return input("Ingresa tu nombre: ")

import operaciones
import utilidades


resultado = operaciones.sumar(5, 3)
utilidades.imprimir_mensaje(f"El resultado de la suma es: {resultado}")
nombre = utilidades.obtener_nombre_usuario()
utilidades.imprimir_mensaje(f"Hola, {nombre}!")

'''Crear y utilizar paquetes
mi_paquete/
    __init__.py //archivo vacío que indica que este directorio es un paquete de Python. siempre debe estar presente en un paquete.
    modulo1.py
    modulo2.py

from mi_paquete import modulo1, modulo2
modulo1.funcion1()
modulo2.funcion2()
    '''