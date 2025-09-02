package src;
// DatosVehiculoApp.java
import java.util.Scanner; // Importa la clase Scanner para leer desde System.in

public class DatosVehiculoApp { // Declara la clase pública con el mismo nombre del archivo
    public static void main(String[] args) { // Punto de entrada del programa Java
        Scanner sc = new Scanner(System.in); // Crea un Scanner asociado a la entrada estándar

        // Declaración de variables: tipos solicitados (String e int)
        String marca;            // Almacena la marca ingresada
        String modelo;           // Almacena el modelo ingresado
        String cilindrada;       // Se solicita como String (según enunciado)
        String tipoCombustible;  // Tipo de combustible (String)
        int capacidadPasajeros;  // Capacidad de pasajeros (int)

        // Solicitar y leer entradas
        System.out.print("Ingrese la marca: ");        // Pide marca
        marca = sc.nextLine();                         // Lee línea completa para marca

        System.out.print("Ingrese el modelo: ");       // Pide modelo
        modelo = sc.nextLine();                        // Lee línea completa para modelo

        System.out.print("Ingrese la cilindrada: ");   // Pide cilindrada (texto)
        cilindrada = sc.nextLine();                    // Lee línea completa para cilindrada

        System.out.print("Ingrese el tipo de combustible: "); // Pide tipo combustible
        tipoCombustible = sc.nextLine();                       // Lee línea completa para combustible

        System.out.print("Ingrese la capacidad en pasajeros (número entero): "); // Pide capacidad
        capacidadPasajeros = sc.nextInt();                           // Lee un entero

        // Salida formateada según enunciado
        System.out.println("La marca que ha ingresado es: " + marca);                 // Imprime marca
        System.out.println("El modelo que ha ingresado es: " + modelo);               // Imprime modelo
        System.out.println("La cilindrada que ha ingresado es: " + cilindrada);       // Imprime cilindrada
        System.out.println("El tipo de combustible es: " + tipoCombustible);          // Imprime combustible
        System.out.println("Tiene una capacidad de " + capacidadPasajeros + " pasajeros."); // Imprime capacidad

        sc.close(); // Libera el recurso Scanner
    }
}