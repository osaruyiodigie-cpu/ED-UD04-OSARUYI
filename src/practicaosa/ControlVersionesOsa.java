package practicaosa;

import java.util.Scanner;

public class ControlVersionesOsa {
    public static void main(String[] args) {
        System.out.println("Inicio del proyecto");
        System.out.println("Trabajando con Git");

        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        int numero = teclado.nextInt();
        System.out.println("El número introducido es: " + numero);
        teclado.close();
        System.out.println("Cambio realizado desde GitHub");
        System.out.println("Estamos trabajando en ramaDatos");
    }
}
