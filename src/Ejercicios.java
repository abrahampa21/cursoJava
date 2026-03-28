
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Abraham
 */
public class Ejercicios {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        /*Ejercicio 1: Pedir por un total de segundos
        Calcular: horas, minutos
         */
        System.out.print("Introduce el total de segundos: ");
        int totalSegundos = input.nextInt();
        int horas = totalSegundos/3600;
        int minutos = (totalSegundos%3600)/60;
        
        System.out.println("Horas: " + horas + ", Minutos: " + minutos);
        
        /*Ejercicio 2: Pedir por la cuenta total y número de personas que comieron
        Dar como respuesta la cantidad a pagar de cada persona
         */
        System.out.print("\nIntroduce la cuenta total: ");
        double cuentaTotal = input.nextDouble();
        System.out.print("¿Cuántas personas comieron?: ");
        int totalPersonas = input.nextInt();

        cuentaTotal /= totalPersonas;
        System.out.println("Total a pagar por persona: " + cuentaTotal + " MXN");

        /*Ejercicio 3: Pedir peso y altura
        Calcular el IMC
         */
        System.out.print("\nIntroduce tu peso en kg: ");
        double peso = input.nextDouble();
        System.out.print("Introduce tu estatura en metros: ");
        double estatura = input.nextDouble();

        if (estatura >= 100) {
            estatura /= 100;
        }

        double imc = peso / (estatura * estatura);
        System.out.printf("\nIMC: %.2f%n", imc);
    }
}
