import java.util.Scanner;

public class Vista {

    private Scanner scanner;

    // Constructor
    public Vista() {
        scanner = new Scanner(System.in);
    }

    // Mostrar menú
    public void mostrarMenu() {

        System.out.println("\n===== CALCULADORA MVC =====");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // Obtener opción del usuario
    public int obtenerOpcion() {
        return scanner.nextInt();
    }

    // Obtener números
    public double[] obtenerNumeros() {

        double[] numeros = new double[2];

        System.out.print("Ingrese el primer número: ");
        numeros[0] = scanner.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        numeros[1] = scanner.nextDouble();

        return numeros;
    }

    // Mostrar resultado
    public void mostrarResultado(double resultado) {
        System.out.println("Resultado: " + resultado);
    }

    // Mostrar errores
    public void mostrarError(String mensaje) {
        System.out.println("Error: " + mensaje);
    }
}