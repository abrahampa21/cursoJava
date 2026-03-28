
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Abraham
 */
public class ejercicios030326 {

    public static void main(String[] args) {
        /*
        Ejercicio 1.
        Sistema de calificaciones.
        Usar un scanner para ingresar la calificación.
        Si la clasificación < 0 or calificaciones > 100 es inválida.
        Dividir la calificación entre 10.
        Si la calificación es 9 o 10 tienes grado A
        Si la calificación es 8 tienes grado B
        Si la calificación es 7 tienes grado C
        Si la calificación es 6 tienes grado D
        el caso default estás reprobado
         */
        Scanner input = new Scanner(System.in);
        System.out.print("Introduce la calificación: ");
        int calificacion = input.nextInt();

        if (calificacion < 0 || calificacion > 100) {
            System.out.println("Calificación inválida");
            return;
        }

        calificacion /= 10;

        switch (calificacion) {
            case 10:
                System.out.println("Grado A");
                break;
            case 9:
                System.out.println("Grado A");
                break;
            case 8:
                System.out.println("Grado B");
                break;
            case 7:
                System.out.println("Grado C");
                break;
            case 6:
                System.out.println("Grado D");
                break;
            default:
                System.out.println("Reprobado");
                break;
        }

        /*
        Ejercicio 2.
        Acceder a una beca.
        
        2.1 Usar Scanner para ingresar tu promedio de prepa y el ingreso familiar.
        2.2 Si el promedio es mayor igual a 9 y el ingreso familiar es menor a 20,000
        entonces tienes beca completa.
        2.3 Si el promedio es mayor igual a 8 tienes beca parcial
        2.4 Si no pierdes el acceso a la beca (sin beca)
         */
        
        System.out.print("\nPromedio de prepa: ");
        double promedioPrepa = input.nextDouble();
        System.out.print("\nIngreso familiar: ");
        double ingresoFamiliar = input.nextDouble();
        
        if(promedioPrepa >= 9 && ingresoFamiliar < 20000){
            System.out.println("Tienes beca completa");
        }else if (promedioPrepa >= 8){
            System.out.println("Tienes beca parcial");
        }else{
            System.out.println("Sin acceso a beca");
        }
 /*
        Ejercicio 3.
        Saludo del día.
        Usar scanner para ingresar la hora del día(0-24);
        Si la hora está entre 5 y las 11 se imprime Buenos días
        Si la hora está entre 12 y 17 se imprime Buenas Tardes
        Si la hora está entre 18 y 23 se imprime Buenas Noches
        Si no, se imprime Hora Inválida
         */
         
        System.out.print("\nIngresa la hora del día: ");
        int hora = input.nextInt();
        
        if(hora >= 5 && hora<=11){
            System.out.println("Buenos días");
        }else if(hora >= 12 && hora <= 17){
            System.out.println("Buenas tardes");
        }else if(hora >= 18 && hora <= 23){
            System.out.println("Buenas noches");
        }else{
            System.out.println("Hora inválida");
        }
    }
}
