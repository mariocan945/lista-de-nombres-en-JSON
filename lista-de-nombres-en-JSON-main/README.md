# Ejercicio 1 – Guardar y cargar una lista de nombres en JSON

Este proyecto muestra cómo **guardar** y **leer** una lista de cadenas (`List<String>`) en un archivo **JSON** usando la librería **Gson** en Java.

## Requisitos

- **Java 17** o superior  
- **Maven 3** o superior  
- Conexión a Internet (para que Maven descargue la dependencia de Gson)

## Estructura del proyecto
Ejercicio1/
├─ pom.xml
└─ src/
└─ main/
└─ java/
└─ com/
└─ ejercicios/
└─ json/
└─ Main.java

## Dependencia principal
El `pom.xml` incluye la librería [Gson](https://github.com/google/gson):

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>

#   Cómo ejecutar


1. Abrir en IntelliJ IDEA
File → Open… → Selecciona la carpeta Ejercicio1.
2. Compilar y ejecutar
En la ventana del proyecto, abre Main.java.
3. Pulsa el botón ▶️ (Run).


#   Funcionamiento


El programa:
1.  Crea un List<String> con algunos nombres de ejemplo.
2.  Guarda la lista en un archivo nombres.json.
3.  Vuelve a leer el archivo y muestra en consola la lista cargada.


Ejemplo de salida en consola:
Nombres: "[\"Ana\",\"Luis\",\"Carlos\",\"Samuel\",\"Adara\",\"Kaylee\"]");


Archivo generado nombres.json:
"[\"Ana\",\"Luis\",\"Carlos\",\"Samuel\",\"Adara\",\"Kaylee\"]");


💡 Tip: Puedes modificar los nombres en el código para probar diferentes datos.
