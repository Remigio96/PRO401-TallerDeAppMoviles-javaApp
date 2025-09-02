# Explicación del programa `DatosVehiculoApp.java`

A continuación se explica el código, resaltando qué hace cada parte, en qué orden ocurre todo.

---

## 1) ¿Qué hace y por qué?

El programa **le pide al usuario** 5 datos de un vehículo (marca, modelo, cilindrada, tipo de combustible y capacidad de pasajeros) y **luego imprime** ese mismo resumen en pantalla. La idea es **practicar entrada/salida por consola** y dejar evidencia del flujo de compilación/ejecución en Java.

---

## 2) Las piezas clave que aparecen

* **`package src;`**: declara que esta clase pertenece al *paquete* `src`. Esto afecta **cómo compilas/ejecutas**.
* **`import java.util.Scanner;`**: trae a mano la clase **Scanner**, que sirve para **leer** desde el teclado (`System.in`).
* **`public class DatosVehiculoApp`**: define la **clase pública** cuyo nombre debe **coincidir** con el archivo.
* **`public static void main(String[] args)`**: es el **método principal**. La JVM empieza a ejecutar **aquí**.
* **`Scanner sc = new Scanner(System.in);`**: crea el lector de teclado.
* **`String` / `int`**: tipos de dato (texto y entero).
* **`System.out.print/println`**: escribe en la consola.
* **`sc.nextLine()` / `sc.nextInt()`**: lee **línea completa** (texto) o **número entero**.

---

## 3) Recorrido del programa

1. **Arranque**: La JVM llama a `main(...)`.
2. **Preparo el lector**: `Scanner sc = new Scanner(System.in)`. Ya se puede leer lo que el usuario teclea.
3. **Declaro variables**: `String marca, modelo, cilindrada, tipoCombustible; int capacidadPasajeros;`

   * Usa `String` para texto y `int` para cantidad de pasajeros.
4. **Pido e ingreso datos**: para cada campo, hace un `print(...)` con la pregunta y **se lee** con `nextLine()` (texto) o `nextInt()` (entero).

   * `nextLine()` sirve para **leer espacios** (por ejemplo, “1.8 L”).
   * Para la capacidad, `nextInt()` **lee solo el número**.
5. **Muestro el resultado**: con `System.out.println(...)` armas frases concatenando texto y variables.
6. **Cierro el scanner**: `sc.close();` Buen hábito: liberar el recurso. (Como el programa termina, no pasa nada malo si no lo cierras, pero es correcto cerrarlo.)

---

## 4) Ejemplo de interacción

```
Ingrese la marca: Toyota
Ingrese el modelo: Corolla
Ingrese la cilindrada: 1.8 L
Ingrese el tipo de combustible: Gasolina
Ingrese la capacidad en pasajeros (número entero): 5
```

**Salida**

```
La marca que ha ingresado es: Toyota
El modelo que ha ingresado es: Corolla
La cilindrada que ha ingresado es: 1.8 L
El tipo de combustible es: Gasolina
Tiene una capacidad de 5 pasajeros.
```

---

## 5) `package src;` 

Si **mantienemos** la línea `package src;`, entonces la **ruta de carpetas** debe reflejar el paquete. Opciones típicas:

* **Opción A (proyecto clásico):**

  * Estructura:

    ```
    proyecto/
      src/             <- raíz de paquetes
        src/           <- paquete "src"
          DatosVehiculoApp.java
    ```
  * Compilar desde la **raíz del proyecto**:

    ```bash
    javac -d . src/src/DatosVehiculoApp.java
    ```
  * Ejecutar (desde la raíz):

    ```bash
    java src.DatosVehiculoApp
    ```

* **Opción B (sin paquetes)**: elimina `package src;` y deja el archivo directo en una carpeta (por ejemplo `src/`). Entonces:

  ```bash
  cd src
  javac DatosVehiculoApp.java
  java  DatosVehiculoApp
  ```

> Si vemos el error **`Could not find or load main class`**, casi siempre es por **desajuste** entre el **package** y la **ruta** desde la que se ejecuta. Hay que asegurarse de que el **`package` coincida** con la carpeta y de ejecutar usando el **nombre calificado** (p. ej., `src.DatosVehiculoApp`).

---