package Modelo;
public class Modelo {

    // Método sumar
    public double sumar(double a, double b) {
        return a + b;
    }

    // Método restar
    public double restar(double a, double b) {
        return a - b;
    }

    // Método multiplicar
    public double multiplicar(double a, double b) {
        return a * b;
    }

    // Método dividir
    public double dividir(double a, double b) {

        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }

        return a / b;
    }
}