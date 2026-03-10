frutas = {"manzana", "banana", "naranja"}
numeros = set([1, 2, 3, 4, 5])
conjunto1 = {1, 2, 3}
conjunto2 = {3, 4, 5}

union = conjunto1 | conjunto2
print(union)  # Imprime {1, 2, 3, 4, 5}

interseccion = conjunto1 & conjunto2
print(interseccion)  # Imprime {3}

diferencia = conjunto1 - conjunto2
print(diferencia)  # Imprime {1, 2}

diferencia_simetrica = conjunto1 ^ conjunto2
print(diferencia_simetrica)  # Imprime {1, 2, 4, 5}
'''
Métodos de conjuntos
add(elemento): agrega un elemento al conjunto.
remove(elemento): elimina un elemento del conjunto. Si el elemento no existe, genera un error.
discard(elemento): elimina un elemento del conjunto si está presente. Si el elemento no existe, no hace nada.
clear(): elimina todos los elementos del conjunto.
pop(): elimina y devuelve un elemento aleatorio del conjunto.
=>Las listas son útiles para colecciones ordenadas y mutables, las tuplas para colecciones ordenadas e inmutables, los diccionarios para almacenar pares clave-valor y los conjuntos para colecciones no ordenadas de elementos únicos.
'''

def saludo(parametro):
    print("¡Hola, mundo!,{parametro}")
saludo(argumento)  # Imprime "¡Hola, mundo!"
cuadrado = lambda x: x ** 2
print(cuadrado(5))  # Imprime 25
# *args // varios argumentos posicionales

#El bloque try contiene el código que puede generar una excepción.
# El bloque except especifica el tipo de excepción que se desea capturar y manejar. Puedes tener múltiples bloques except para manejar diferentes tipos de excepciones.
#El bloque finally es opcional y se ejecuta siempre, independientemente de si ocurrió una excepción o no. Se utiliza comúnmente para realizar tareas de limpieza o liberación de recursos.
def funcion():
    # Código que puede generar una excepción personalizada
    if condicion:
        raise Exception("Descripción del error")
try:
    funcion()
except Exception as e:
    print(f"Error: {str(e)}")