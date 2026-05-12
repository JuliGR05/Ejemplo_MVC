import Modelo.Modelo;
import Vista.Vista;

public class Controlador {

    private Modelo modelo;
    private Vista vista;

    // Constructor
    public Controlador() {

        modelo = new Modelo();
        vista = new Vista();
    }

    // Método principal
    public void ejecutar() {

        int opcion;

        do {

            // Mostrar menú
            vista.mostrarMenu();

            // Leer opción
            opcion = vista.obtenerOpcion();

            // Verificar operaciones válidas
            if (opcion >= 1 && opcion <= 4) {

                // Pedir números
                double[] numeros = vista.obtenerNumeros();

                double a = numeros[0];
                double b = numeros[1];

                double resultado = 0;

                try {

                    switch (opcion) {

                        case 1:
                            resultado = modelo.sumar(a, b);
                            break;

                        case 2:
                            resultado = modelo.restar(a, b);
                            break;

                        case 3:
                            resultado = modelo.multiplicar(a, b);
                            break;

                        case 4:
                            resultado = modelo.dividir(a, b);
                            break;
                    }

                    // Mostrar resultado
                    vista.mostrarResultado(resultado);

                } catch (ArithmeticException e) {

                    vista.mostrarError(e.getMessage());
                }

            } else if (opcion != 5) {

                vista.mostrarError("Opción inválida");
            }

        } while (opcion != 5);

        System.out.println("Programa finalizado.");
    }
}