/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */



package Calculadora;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {

    // Atributos privados
    private double num1;
    private double num2;

    // Constructor por defecto
    public Calculadora() {
        this.num1 = 0;
        this.num2 = 0;
    }

    // Métodos
    public void establecerNumeros(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public double sumar() {
        return num1 + num2;
    }

    public double restar() {
        return num1 - num2;
    }

    public double multiplicar() {
        return num1 * num2;
    }

    public double dividir() throws ArithmeticException {
        if (num2 == 0) {
            throw new ArithmeticException("Error: No se puede dividir entre cero.");
        }
        return num1 / num2;
    }

    // Método principal
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        int opcion;

        do {
            System.out.println("\n===== Menu Calculadora Matematica =====");
            System.out.println("1. Ingresar numeros");
            System.out.println("2. Sumar");
            System.out.println("3. Restar");
            System.out.println("4. Multiplicar");
            System.out.println("5. Dividir");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            // Validar entrada
            while (!entrada.hasNextInt()) {
                System.out.println("Error: Debe ingresar un numero valido.");
                entrada.next(); // limpiar entrada incorrecta
                System.out.print("Seleccione una opcion: ");
            }

            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Ingrese el primer numero: ");
                        double num1 = entrada.nextDouble();
                        System.out.print("Ingrese el segundo numero: ");
                        double num2 = entrada.nextDouble();
                        calculadora.establecerNumeros(num1, num2);
                        System.out.println("Numeros establecidos correctamente.");
                    } catch (InputMismatchException e) {
                        System.out.println("Error: debe ingresar valores numericos.");
                        entrada.nextLine(); // limpiar el buffer
                    }
                    break;

                case 2:
                    System.out.println("Resultado de la suma: " + calculadora.sumar());
                    break;

                case 3:
                    System.out.println("Resultado de la resta: " + calculadora.restar());
                    break;

                case 4:
                    System.out.println("Resultado de la multiplicacion: " + calculadora.multiplicar());
                    break;

                case 5:
                    try {
                        System.out.println("Resultado de la division: " + calculadora.dividir());
                    } catch (ArithmeticException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente nuevamente.");
                    break;
            }

        } while (opcion != 0);

        entrada.close();
    }
}
