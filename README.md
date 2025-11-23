Hash

Es un programa que permite leer un archivo de texto con pares de datos (clave, valor), almacenarlos en un HashMap, ordenarlos por la clave numérica y generar un nuevo archivo con los registros organizados.

Metodo
    Se lee cada linea del archivo
    Se separa en: clave (entero) y valor (texto)
    Cada por clave-valor se almacena en una tabla Hash
    Una tabla hash no guarda orden , por lo que: se extraen las claves, se ordenan los Collections.sort()
    Se reconstruye la tabla en orden ascendente
    Se escribe la salida en el archivo

Explicación del programa
    Paso 1: Se ejecuta la parte del código // Método principal del proceso // en el cual se pedirá al usuario que 
    ingrese el nombre del archivo que se va a leer. Al dar enter, también solicitará el nombre del archivo en el cual se 
    almacenarán los resultados de los datos ordenados.
    Paso 2: Después, el archivo de entrada se dirige a // leer archivo // que se encuentra dentro del método principal. 
    Esta parte del código llama al método // Leer archivo y regresar HashMap //. En este paso, el programa lee el 
    archivo línea por línea, separa cada elemento en dos partes (clave numérica y valor en texto, por ejemplo un nombre) 
    y los guarda en un HashMap. Si ocurre algún error al leer el archivo, se muestra un mensaje de error.
    Paso 3: Los datos obtenidos del archivo se convierten en un HashMap y se dirigen al proceso de // ordenar claves //. 
    Aquí el programa obtiene todas las claves numéricas del HashMap, las guarda en una lista y las ordena con 
    Collections.sort() en orden ascendente. De esta manera, los valores asociados (nombres) quedan organizados según su 
    clave.
    Paso 4: Posteriormente, en el método // Guardar HashMap ordenado //, se crea el archivo de salida con el nombre que 
    el usuario ingresó. En este archivo se escribe cada par clave → valor ya ordenado. Si ocurre algún error en esta 
    parte, el programa manda un mensaje de error al crear el archivo.
    Paso 5: Como último paso, se regresa nuevamente al // Método principal del proceso // y dentro de él se ejecuta la 
    parte de // Guardar //. Si todo fue correcto, se muestra un mensaje indicando que el ordenamiento se completó y el 
    nombre del archivo en el cual se guardó. En caso contrario, si existiera algún error en cualquier parte del proceso, 
    se muestra un mensaje de error.