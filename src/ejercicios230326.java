
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Abraham
 */
public class ejercicios230326 {

    public static void main(String[] args) {
        /*
//Retos - Actividad
        // 1.Cuenta las palabras que empiezan con una letra especifica
        //Crear un ArrayList e insertarle algunas palabras
        //Pedir al usuario que ingrese una letra para contar las palabras que empiecen con esa letra
       
        // 2. Encuentra elementos iguales entre dos listas
        //Crea dos listas y agrega varios numeros a cada una.
        //Imprime los elementos iguales en ambas listas
       
        // 3. Encuentra el segundo numero mas grande
        // Guarda varios numeros en un ArrayList
        // Encuentra el segundo numero mas grande
         */

        //1.
        ArrayList<String> words = new ArrayList();
        words.add("Campeche");
        words.add("Tamaulipas");
        words.add("Sonora");
        words.add("Chetumal");
        words.add("Jalisco");

        int count = 0;
        Scanner input = new Scanner(System.in);

        System.out.print("Introduce una letra para buscar: ");
        char letter = input.next().toLowerCase().charAt(0);

        for (int i = 0; i < words.size(); i++) {
            String currentWord = words.get(i);
            String currentWordLowered = currentWord.toLowerCase();
            if (currentWordLowered.contains(String.valueOf(letter))) {
                count++;
            }
        }

        System.out.println("Número de palabras que contienen la letra " + letter + ": " + count);

        //2.-
        ArrayList<Integer> numbersArray1 = new ArrayList();
        ArrayList<Integer> numbersArray2 = new ArrayList();
        ArrayList<Integer> equalNumbers = new ArrayList();

        numbersArray1.add(10);
        numbersArray1.add(20);
        numbersArray1.add(30);
        numbersArray1.add(40);
        numbersArray1.add(50);

        numbersArray2.add(20);
        numbersArray2.add(40);
        numbersArray2.add(50);
        numbersArray2.add(10);
        numbersArray2.add(70);
        numbersArray2.add(80);

        for (int i = 0; i < numbersArray1.size(); i++) {
            int number = numbersArray1.get(i);

            if (numbersArray2.contains(number)) {
                equalNumbers.add(number);
            }
        }

        System.out.println("Números iguales: " + equalNumbers);

        //3.- 
        ArrayList<Integer> numbers = new ArrayList();
        numbers.add(50);
        numbers.add(60);
        numbers.add(70);
        numbers.add(80);
        numbers.add(90);
        numbers.add(100);

        int maxNumber = Integer.MIN_VALUE;
        int secondMaxNumber = Integer.MIN_VALUE;
        
        for (int i = 0; i < numbers.size(); i++) {
            int number = numbers.get(i);
            
            if(number > maxNumber){
                secondMaxNumber = maxNumber;
                maxNumber = number;
            }else if(number > secondMaxNumber && number != maxNumber){
                secondMaxNumber = number;
            }
        }
        
        System.out.println("Segundo numero más grande: " + secondMaxNumber);

    }
}
