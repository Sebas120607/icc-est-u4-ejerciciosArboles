## Practica de los ejercicios de los Arboles.

**Nombre** Sebastian Cabrera Lima 
**Fecha** 23/06/2026

## Ejercicio 1 Insert:

![alt text]({03CB05B3-D7E3-41FE-9D40-30351077260D}.png)
![alt text]({38EB4992-D1AE-4EAC-8010-8CF918D22508}.png)
## Observaciones ##
Este código implementa un árbol binario de búsqueda (BST) en Java, donde los números de un arreglo se insertan uno por uno respetando la regla de que los valores menores van a la izquierda y los mayores a la derecha. Esto se hace mediante un método recursivo que va ubicando cada nodo en su posición correcta. Además, incluye un método para imprimir el árbol en consola de forma visual, mostrando primero la parte derecha, luego el nodo y después la izquierda para representar mejor su estructura.

## Ejercicio 2: Invertir un Arbol Binario:

![alt text]({2522B7FF-8C8D-4C8A-A1B5-D72E3C668AAA}.png)
![alt text]({9C78B387-7E7B-465D-8C48-BD5FD4DA6121}.png)
## Observaciones ##
Este código resuelve el clásico ejercicio de Estructuras de Datos de invertir un árbol binario. Primero arma el árbol normal y luego la función invertTree usa recursividad para ir intercambiando el hijo izquierdo por el derecho en cada nodo. Al final, imprime el árbol en la consola antes y después del proceso para que el profe pueda comprobar visualmente el efecto espejo.

## Ejercicio 3: Listar Niveles en Listas Enlazadas:

![alt text]({E9DBD33E-1CC2-407D-83C4-B22694BD95CD}.png)
![alt text]({980C2431-5433-402E-8D48-336A9B4D55EF}.png)
## Observaciones ##
Este código hace un recorrido en anchura (BFS) usando una cola (Queue) para procesar el árbol nivel por nivel. La idea es sencilla: metemos el nodo raíz a la cola y luego usamos un ciclo para sacar los nodos del nivel actual, los guardamos en una sublista, y metemos a sus hijos en la cola para la siguiente vuelta. El gran truco aquí es usar queue.size() al inicio de cada iteración; eso nos dice exactamente cuántos nodos pertenecen a ese nivel en particular para no mezclar las cosas. Al final, simplemente juntamos todas esas sublistas y las retornamos.

## Ejercicio 4: Calcular la Profundidad Maxima:

![alt text]({FD26F0EF-F9F7-4C5C-AAB9-7051A6831E79}.png)
![alt text]({279D1F19-B832-4504-A742-16476038F47F}.png)
## Observaciones ##
Básicamente, este método saca la altura máxima del árbol usando pura recursividad. El caso base es súper simple: si chocamos con un nodo vacío (null), devolvemos 0 porque ahí termina el camino. Si no, el algoritmo se divide y calcula por separado la profundidad de la rama izquierda y la de la derecha; luego, simplemente agarra a la rama ganadora usando Math.max() y le suma 1 para contarse a sí mismo dentro de ese nivel. Es el típico algoritmo de Búsqueda en Profundidad (DFS) que siempre nos ponen en los exámenes de Estructuras de Datos para comprobar si de verdad le entendemos a la recursividad.

## Conclusiones ##
Dominio de la recursividad: La práctica demostró que la recursividad es una herramienta fundamental para manipular árboles binarios. Algoritmos que iterativamente serían complejos y extensos, como la inversión del árbol (efecto espejo) y el cálculo de la profundidad máxima, se resuelven de forma elegante y eficiente en pocas líneas de código gracias a la pila de llamadas del sistema.

Contraste entre BFS y DFS: Se logró comprender y aplicar de manera práctica la diferencia entre los dos recorridos principales de grafos/árboles. Se utilizó Búsqueda en Profundidad (DFS) de forma implícita en la recursividad para calcular la altura, y Búsqueda en Anchura (BFS) apoyada por una Cola (Queue) para procesar e imprimir los nodos nivel por nivel.

Integración de Estructuras de Datos: El ejercicio evidenció que las estructuras de datos rara vez trabajan aisladas. Para resolver los requerimientos del árbol binario, fue estrictamente necesario apoyarse en otras estructuras lineales clásicas, concretamente Listas Enlazadas (LinkedList) y Colas (Queue), demostrando la importancia de elegir la herramienta adecuada para cada subtarea.

## Recomendaciones ##
Cuidado con los casos raros: Hay que probar el código con árboles desbalanceados. Por ejemplo, si metes números ya ordenados (1, 2, 3, 4), el árbol se vuelve una sola línea hacia la derecha. Probar esto nos salva de sorpresas en la calificación.

Pensar en la memoria: Es buena idea acostumbrarnos a analizar cuánto tiempo y memoria gasta nuestro código (la famosa notación Big O). Aquí corre súper rápido, pero si tuviéramos millones de datos, la cola del recorrido por niveles podría consumir demasiada memoria RAM.

Intentarlo sin recursividad: Como reto personal, estaría genial intentar hacer esto mismo usando bucles normales y una Pila en lugar de recursividad. Es el típico "truco" que te piden en las entrevistas de trabajo para complicarte la vida.

Ser más ordenados: Aunque por comodidad (y por las prisas de la tarea) a veces metemos todo en el archivo App.java, la mejor práctica siempre será poner cada clase en su propio archivo. Así el código respira mejor y el profe ve que trabajamos limpio.

