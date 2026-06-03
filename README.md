# Universidad Politécnica Salesiana

## Proyecto: Comparativa de metodos
## Estudiante: Micaella Bustos Farías


## Practica 4: Benchmarking 
### Fecha: 2026/06/1
### Descripción: 
 ![alt text](image.png)
 ![alt text](image-1.png)
 ### Observación:
En el tamaño de 10.000 QuickSort fue mucho más rápido.
En el tamaño de 50.000 la diferencia entre ambos métodos es muy grande.
En el tamaño de 100.000 Insercion termino haciendo demasiado tiempo en comparación con QuickSort.

![alt text](image-2.png)
### Observación:
En el tamaño 10.001 la diferencia entre ambos métodos no es tan grande.
En el tamaño 50.001 más rápido es Inserción.
En el tamaño 100.001 QuickSort termino más que Inserción al estar casi ordenado.
## Análisis requerido:
### ¿Qué algoritmo fue más rápido en el escenario desordenado?
En el escenario desordenado se puedo observar que a pesar de ser distintos tamaños los arreglos quien tuvo un mejor tiempo fue el método de QuickSort.
### ¿Qué algoritmo fue más rápido en el escenario casi ordenado?
En el escenario casi ordenado se puedo observar una diferencia de los métodos en este caso tuvo un mejor tiempo fue el método de Inserción, a pesar de los tamaños de los arreglos, aunque en el tamaño de 10.001 no fue tan grande la diferencia en el resto si se ve una mayor diferencia.
### ¿El crecimiento del tamaño de muestra afectó por igual a los dos algoritmos?
No, no les afecto por igual porque a el método de Inserción le afecto mucho mas que a QuickSort en datos desordenados. Por ejemplo, con 100.000 elementos Inserción tardo 324906.5873 ms mientras que en QuickSort solo tardó 230.1185 ms.
### ¿Por qué Inserción puede mejorar cuando el arreglo ya está casi ordenado?
Inserción es un método que trabaja elemento por elemento y si ya esta ordenado no hace casi anda por eso en el arreglo que está casi ordenado solo tiene que mover el ultimo elemento nuevo.
### ¿Por qué QuickSort suele ser mejor cuando los datos están muy desordenados?
Porque QuickSort divide el arreglo en partes y ordena cada parte por separado, entonces con datos desordenados el pivote divide bien el arreglo y realiza menos comparaciones.
## CONCLUSIONES:
Se debe redactar al menos tres conclusiones propias. Las conclusiones deben
estar relacionadas directamente con los tiempos obtenidos.

### Conclusión 1:
Ambos métodos son útiles, pero todo va a depender de si el arreglo esta casi ordenado o desordenado, teniendo conocimiento de eso se puede saber que método usar.

### Conclusión 2:
Al momento de ejecutar el programa se iba demorando mucho a medida que los tamaños de los arreglos aumentaban.

### Conclusión 3:
El método más conveniente a usar seria QuickSort porque si  se trabaja con arreglos grandes lo mas probable es que estén desordenados, y en caso QuickSort demostró ser mucho más rápido que Inserción según los resultados obtenidos en esta práctica.



