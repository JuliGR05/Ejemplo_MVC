package Vista;

import java.util.Scanner;

public class Vista {

    Scanner scanner = new Scanner(System.in);

    // Mostrar menú
    public void mostrarMenu() {

        System.out.println("\n=== CALCULADORA MVC ===");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Salir");
    }

    // Leer opción
    public int leerOpcion() {

        System.out.print("Seleccione una opción: ");
        return scanner.nextInt();
    }

    // Leer número
    public double leerNumero() {

        return scanner.nextDouble();
    }

    // Mostrar resultado
    public void mostrarResultado(double resultado) {

        System.out.println("Resultado: " + resultado);
    }

    // Mostrar error
    public void mostrarError(String mensaje) {

        System.out.println("Error: " + mensaje);
    }
}