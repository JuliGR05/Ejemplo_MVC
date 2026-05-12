package Controlador;

import Modelo.Modelo;
import Vista.Vista;

public class Controlador {

    //Crear objetos de Modelo y Vista
    Modelo modelo = new Modelo();
    Vista vista = new Vista();

    public void ejecutar() { //Método principal 

        int opcion;

        do {

            vista.mostrarMenu(); //Controlador pide a la Vista que muestre el menú

            opcion = vista.leerOpcion();

            if (opcion >= 1 && opcion <= 4) {

                System.out.print("Ingrese el primer número: ");
                double a = vista.leerNumero();

                System.out.print("Ingrese el segundo número: ");
                double b = vista.leerNumero();

                try {

                    double resultado = 0;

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

                    vista.mostrarResultado(resultado);

                } catch (ArithmeticException e) {

                    vista.mostrarError(e.getMessage());
                }

            } else if (opcion != 5) {

                vista.mostrarError("Opción inválida");
            }

        } while (opcion != 5);

        System.out.println("Programa finalizado");
    }
}