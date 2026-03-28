
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Abraham
 */
public class clase130326 {

    public static void main(String[] args) {
        //ARREGLOS
        Scanner input = new Scanner(System.in);
        int[] array;
        //int[] array2 = new int[10];

        int[] array2 = {10, 15, 20, 25, 30, 35, 40, 45, 50, 55};

        for (int i = 0; i < array2.length; i++) {
            System.out.print("Posición actual: " + i);
            System.out.println(" Elemento actual: " + array2[i]);
        }

        int total = 10;
        int[] array3 = new int[total];

        for (int i = 0; i < array3.length; i++) {
            array3[i] = i + 1;
        }

        //Leer un arreglo
        for (int i = 0; i < array3.length; i++) {
            System.out.println(array3[i]);
        }

        /*
        Calificaciones de estudiantes
        Sacar promedio
        Sacar la calif mas baja
        sacar la calif mas alta
        la cantidad de estudiantes que pasaron el curso (>=70)
         */
        int totalAlumnos = 10;
        int[] calificaciones = new int[totalAlumnos];
        for (int i = 0; i < totalAlumnos; i++) {
            System.out.print("Introduce la calificación del alumno" + (i + 1) + ": ");
            calificaciones[i] = input.nextInt();
        }

        int suma = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        int aprobados = 0;

        for (int i = 0; i < totalAlumnos; i++) {
            suma += calificaciones[i];

            if (calificaciones[i] > highest) {
                highest = calificaciones[i];
            }

            if (calificaciones[i] < lowest) {
                lowest = calificaciones[i];
            }

            if (calificaciones[i] >= 70) {
                aprobados++;
            }
        }

        double promedio = suma / totalAlumnos;

        System.out.println("El promedio es: " + promedio);
        System.out.println("Calificación más alta: " + highest);
        System.out.println("Calificación más baja: " + lowest);
        System.out.println("Cantidad de aprobados: " + aprobados);

    }
}
