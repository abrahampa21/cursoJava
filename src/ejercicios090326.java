
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Abraham
 */
public class ejercicios090326 {

    public static void main(String[] args) {
        /*Ejercicio 1
        Pedir al usuario ingresar números enteros
        Continuar pidiendo números hasta que el usuario ingrese al 0
        Imprimir la suma de todos los números ingresados
         */
        Scanner input = new Scanner(System.in);

        int suma = 0;
        int numero;
        do {
            System.out.print("Introduce un número: ");
            numero = input.nextInt();
            suma += numero;
        } while (numero != 0);

        System.out.println("Suma: " + suma);

        /*
        Ejercicio 2
        Pedir al usuario ingresar un número
        Imprimir la secuencia de fibonacci hasta el número dado
         */
        
        System.out.print("Introduce un número: ");
        int numero2 = input.nextInt();
        int num1 = 0, num2 = 1;
        
        for (int i = 1; i <= numero2; i++) {
            System.out.print(num1 + " ");
            int suma2 = num1 + num2;
            num1 = num2;
            num2 = suma2;
            
        }
        
 /*
        Ejercicio 3
        Pedir al usuario ingresar una contraseña
        Seguir pidiendo la contraseña hasta que sea la correcta
        Definir una contraseña
        Sacar el mensaje de "acceso correcto"
        Usar DO-WHILE
         */
        String password = "admin";
        String userPassword;

        do {
            System.out.print("Introduce la contraseña: ");
            userPassword = input.nextLine();
            System.out.println(userPassword.equals(password) ? "Acceso correcto" : "Acceso denegado");

        } while (!userPassword.equals(password));

        /*Ejercicio 4
        Un número es pefecto cuando la suma de sus divisores son iguales al número
        Pedir al usuario un número
        Checar si es perfecto
         */
        
        int suma4 = 0;
        System.out.print("Introduce un número: ");
        int numero4 = input.nextInt();
        
        for (int i = 1; i < numero4; i++) {
            if(numero4%i==0){
                suma4 += i;
            }
        }
        
        System.out.println(suma4 == numero4 ? "Es perfecto" : "No es perfecto");
        
 /*
        Ejercicio 5
        Pedir al usuario 10 números
        Contar cuántas veces se repite el número 5
        Los números a ingresar van entre 0 a 10
         */
 
         int contador = 0;
         for (int i = 0; i < 10; i++) {
             System.out.print("Introduce un número: ");
             int numero5 = input.nextInt();
             if(numero5 == 5){
                 contador++;
             }
        }
         
         System.out.println("El número 5 se repitió " + contador + " veces");
    }
}
