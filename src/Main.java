
import java.util.Scanner;

/**
 *
 * @author Abraham
 */
public class Main {

    public static void main(String[] args) {
        int squareSide = 4;
        int squareArea = squareSide * squareSide;
        String response = "El cuadrado tiene lado de " + squareSide + " y su area es: " + squareArea;

        //Concatenacion de texto con otros tipo de datos
        int sueldo = 100;
        double iva = 0.16;
        String tax = "Si gano " + sueldo + " ¿Cuánto me quita el SAT? R: " + (sueldo * iva);
        String tax2 = "Si gano " + sueldo + " ¿Cuánto me queda el SAT? R: " + (sueldo - (sueldo * iva));

        //INPUT de varios tipos de datos ---------------
        String name = "Abraham";
        int birthYear = 1992;
        String ocupation = "Programador";
        String workPlace = "ITES";
        int height = 180;

        Scanner input = new Scanner(System.in);

        System.out.println("Ingresa tu nombre");
        name = input.next();
        System.out.println("Ingresa tu año de nacimiento");
        birthYear = input.nextInt();
        System.out.println("Ingresa tu ocupacion");
        ocupation = input.next();
        System.out.println("Ingresa tu altura");
        height = input.nextInt();

        System.out.print("Hola mi nombre es " + name + ". ");
        System.out.print("Tengo " + (2026 - birthYear) + ". ");
        System.out.print("Trabajo de " + ocupation + ".");
        System.out.println("Mi altura es " + height);

        //---------------TEMPERATURA----------------
        System.out.println("Ingresa la temperatura en Celsius");
        double celsius = input.nextDouble();

        double farenheit = (celsius * 9 / 5) + 32;

        System.out.println("Temperatura en Farenheit es: " + farenheit);

        //SUMA
        int sum = (10 - (2 + 3)) * 2;
        System.out.println("La suma es: " + sum);

    }

}
