print("hallo welt")
a = 10
b = 3


suma = a + b   # 13
resta = a - b    # 7
multiplicacion = a * b    # 30
division = a / b   # 3.333333333
división_entera = a // b   # 3
modulo = a % b   # 1
exponenciacion = a ** b   # 1000

resultado_and = (a > 5) and (b < 5)   # True
resultado_or = (a > 15) or (b < 5)   # True
resultado_not = not (a > 5)   # False

calificacion = 85


if calificacion >= 90:
    print ("Excelente")

elif calificacion >= 80:
    print ("Muy bueno")

elif calificacion >= 70:
    print ("Bueno")

else:
    print ("Necesita mejorar")

frutas = ["manzana", "banana", "naranja"]
for fruta in frutas:
    print(fruta)

''' Metodos de listas comunes:
append(elemento): agrega un elemento al final de la lista.
insert(indice, elemento): inserta un elemento en una posición específica de la lista.
remove(elemento): elimina la primera aparición de un elemento en la lista.
pop(indice): elimina y devuelve el elemento en una posición específica de la lista.
sort(): ordena los elementos de la lista en orden ascendente.
reverse(): invierte el orden de los elementos en la lista.'''
#nueva_lista = [expresion for elemento in secuencia if condicion]
numeros = [1, 2, 3, 4, 5]
cuadrados = [x ** 2 for x in numeros if x % 2 == 0]
print(cuadrados)  # Imprime [4, 16]
'''
A diferencia de las listas, las tuplas son inmutables, lo que significa que no se pueden modificar una vez creadas.
count(elemento): devuelve el número de veces que aparece un elemento en la tupla. 
index(elemento): devuelve el índice de la primera aparición de un elemento en la tupla. Se puede especificar el inicio y fin de la búsqueda. 
len(tupla): devuelve la longitud de la tupla.
''' 