
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abraham
 */
public class Clase030326 {

    public static void main(String[] args) {
        //Condiciones if, else if, switch
        int promedio = 91;

        if (promedio >= 90) {
            System.out.println("Grado A");
        } else if (promedio >= 80) {
            System.out.println("Grado B");
        } else if (promedio >= 70) {
            System.out.println("Grado C");
        } else {
            System.out.println("Reprobado");
        }

        int dia = 1;

        //Switch tradicional
        switch (dia) {
            case 1:
                System.out.println("Hoy es lunes");
                break;
            case 2:
                System.out.println("Hoy es martes");
                break;
            case 3:
                System.out.println("Hoy es miércoles");
                break;
            default:
                System.out.println("Fuera de rango");
                break;
        }
        
        //Switch moderno
        switch(dia){
            case 1 -> System.out.println("Lunes");
            case 2 -> System.out.println("Martes");
            case 3 -> System.out.println("Miércoles");
            default -> System.out.println("Fuera de rango");
        }
        
        int edad = 17;
        boolean tieneTicket = false;
        
        if(edad >= 18 && tieneTicket){
            System.out.println("Bienvenido al concierto");
        }else if(edad < 18){
            System.out.println("Eres menor!!");
        }else{
            System.out.println("Necesitas ticket");
        }
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter vehicle type (CAR/TRUCK)");
        String vehicleType = scanner.nextLine();
        
        System.out.println("Enter hours parked: ");
        int hours = scanner.nextInt();
        
        if(vehicleType.equals("CAR") && hours <= 2){
            System.out.println("Parking cost $5");
        }else if(vehicleType.equals("CAR")){
            System.out.println("Parking cost $10");
        }else if(vehicleType.equals("TRUCK")){
            System.out.println("Parking cost $20");
        }else{
            System.out.println("Invalid vehicle"
                    + ""
                    + "");
        }
        
    }
}
