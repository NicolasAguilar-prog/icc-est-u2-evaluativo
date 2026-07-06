# Evaluativo
* Nicolás Aguilar
* 6/7/2026

## EJERCICIO 1
En el primer ejercicio ocupe un Set debido a que no deberian existir duplicados, tambien ocupe el TreeSet ya que debe tener una forma de ordenar, el criterio es que en base a prioridad debo ordenarlos de mayor a menor, si son iguales, se ordena por nombre del tecnico de forma ascendente, si son duplicados solo se guarda uno.
Luego de hacer las comparaciones, filtro los tickets segun la prioridad minima, si es mayor o sea cumple el parametro se lo ingresa al set y al final lo retorno.
Esa es la logica para la resolucion del ejercicio 1.
(Me fallo la logica de comparacion dentro del tree)
## EJERCICIO 2
En el segundo metodo hice un map ya que lo que debo retornar es una especie de diccionario donde se ordena dentro de prioridades altas, bajas y medias. Esto son las key, luego creo un Set para que no exista duplicados y ahora uso ese set como Value, para que pueda tener una especie de "Lista" donde se almacenen todos los tickets de alta, baja o media prioridad.
finamente debo poer dentro de ese set solo el listado de CODIGOS, de la parte numerica del codigo del ticket.
