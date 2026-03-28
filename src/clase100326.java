
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Abraham
 */
public class clase100326 {

    public static void main(String[] args) {
        /*TODO code application logic here
        Calculadora menu
        1. Suma
        2. Restar
        3. Multiplicar
        4. Salir
        Escoge una opción: 1
        Ingresa el primer número: 6
        Ingresa el primer número: 10
        Resultado: 16
        Menu...
         

        Scanner input = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("Menu de calculadora");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Salir");
            System.out.print("Escoge una opción: ");
            opcion = input.nextInt();

            int numero1;
            int numero2;
            int resultado;
            switch (opcion) {
                case 1:
                    System.out.print("Ingresa el primer número: ");
                    numero1 = input.nextInt();
                    System.out.print("Ingresa el segundo número: ");
                    numero2 = input.nextInt();
                    resultado = numero1 + numero2;
                    System.out.println("El resultado es: " + resultado);
                    break;
                case 2:
                    System.out.print("Ingresa el primer número: ");
                    numero1 = input.nextInt();
                    System.out.print("Ingresa el segundo número: ");
                    numero2 = input.nextInt();
                    resultado = numero1 - numero2;
                    System.out.println("El resultado es: " + resultado);
                    break;
                case 3:
                    System.out.print("Ingresa el primer número: ");
                    numero1 = input.nextInt();
                    System.out.print("Ingresa el segundo número: ");
                    numero2 = input.nextInt();
                    resultado = numero1 * numero2;
                    System.out.println("El resultado es: " + resultado);
                    break;
                case 4:
                    return;
                default:
                    return;
            }
        }
        input.close();
        
         */

 /*
        Calculadora de promedio
        1. Ingresa la cantidad de estudiantes
        1.2 Ingresar la calificación de cada estudiante
        1.3 Calcular promedio
        2. Ingresa la suma de calificaciones y cantidad de estudiantes
        2.1 Calcular promedio
        3. Salir
         */
 /*
        Scanner input = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 3) {
            System.out.println("Calculadora de promedio");
            System.out.print("1. Ingresa la cantidad de estudiantes: ");
            System.out.print("2. Ingresa la suma de calificaciones y cantidad de estudiantes: ");
            System.out.println("3. Salir");
            opcion = input.nextInt();

            int numeroEstudiantes;

            switch (opcion) {
                case 1:
                    System.out.println("Número de estudiantes");
                    numeroEstudiantes = input.nextInt();
                    int suma = 0;
                    for (int i = 0; i < numeroEstudiantes; i++) {
                        System.out.print("Ingresa la calificación: ");
                        double calificacion = input.nextDouble();
                        suma += calificacion;
                    }
                    
                    double resultado = suma / numeroEstudiantes;
                    
                    System.out.println("El promedio del grupo es: " + resultado);
                    break;
                case 2:
                    System.out.print("Ingresa el total de calificaciones y cantidad de alumnos: ");
                    double totalCalif = input.nextDouble();
                    int alumnos = input.nextInt();
                    System.out.println("El promedio es: " + (totalCalif/alumnos));
                    break;
                case 3:
                    return;
                default:
                    return;
            }
        }

         */
 /*
         for (int i = 0; i < 3; i++) { //i = filas
             for (int j = 0; j < 3; j++) { //j = columnas
                 System.out.println(i + " " + j);
             }
        }
         
         for (int i = 1; i <= 5; i++) {
             System.out.println("i = " + i);
             for (int j = 1; j <= 5; j++) {
                 System.out.print("*");
             }
             System.out.println();
        }
         */
 /*
         int number = 1;
         for (int i = 1; i <= 4; i++) {
             for (int j = 1; j <= 4; j++) {
                 //System.out.print(number + " ");
                 number++;
             }
             //System.out.println();
        }
         for (int i = 1; i <= 5; i++) {
             for (int j = 1; j <= i; j++) {
                 System.out.print("*");
             }
             
             System.out.println();
        }
         
         for (int i = 1; i <= 5; i++) {
             for (int j = 1; j <= i; j++) {
                 System.out.print(j + " ");
             }
             System.out.println();
        }

         */
 /*
         for (int i = 1; i <= 10; i++) {
             for (int j = 1; j <= 10; j++) {
                 System.out.print((i*j) + " ");
             }
             System.out.print("\n");
        }

         *//*
        for (int i = 0; i < 4; i++) {
            for (int j = 2; j <=10; j+=2) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        
        for (int i = 1; i <= 8; i++) {
            for (int j = 2; j <= 10; j++) {
                if ((i+j)%2 == 0) {
                    System.out.print("# ");
                } else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
         
        for (int i = 1; i <= 7; i++) {
            for (int j = 1; j <= 7; j++) {
                if (i == (7 / 2) + 1 || j==(7/2) + 1) {
                    System.out.print("* ");
                } else {
                    System.out.print(". ");
                }

            }
            System.out.println();
        }
         */

        for (int i = 1; i <= 7; i++) {
            for (int j = 1; j <= 7; j++) {
                if (i==1 || i==7 || j==1 || j==7 ) {
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }

    }
}
