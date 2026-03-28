/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;

public class clase230326 {

    public static void main(String[] args) {
        /*
        ArrayList<Integer> numeros = new ArrayList();
        numeros.add(10);
        numeros.add(20);
        numeros.add(10);
        numeros.add(15);
        numeros.add(20);
        numeros.add(15);
        numeros.add(30);
        numeros.add(35);
        numeros.add(20);
        numeros.add(10);

        for (int i = numeros.size()-1; i >0; i--) {
            int numeroActual = numeros.get(i);
            int contador = 0;
            for(int j = 0; j<numeros.size(); j++) {
                if(numeroActual == numeros.get(j)){
                    contador++;
                }
                if(contador>1){
                    numeros.remove(i);
                    break;
                }
            }
        }
        
        System.out.println("Numeros: " + numeros);
         */

 /*
        5. Modify elements in a list
        1. Store 5 prices in an ArrayList
        2. Increase every price by 10%
        3. Update the list using set();
        4. Print the updated prices.
         
        ArrayList<Double> precios = new ArrayList();
        precios.add(110.0);
        precios.add(1200.0);
        precios.add(250.0);
        precios.add(430.0);
        precios.add(500.0);
        
        for (int i = 0; i < precios.size(); i++) {
            Double precioActual = precios.get(i);
            Double precioNuevo = (precioActual * 0.1) + precioActual;
            precios.set(i,precioNuevo);
        }
        
        System.out.println("Precios nuevos: " + precios);

    }
        
    
    /*
    3. Count words longer than five characters
    
    1. Store words in an ArrayList
    2. Count how many words have more than five letters;
        
        ArrayList<String> words = new ArrayList();
        words.add("JavaScript");
        words.add("Casa");
        words.add("Java");
        words.add("Spider-Man");
        words.add("Hola");

        int contador = 0;

        for (int i = 0; i < words.size(); i++) {
            String palabraActual = words.get(i);
            int tamano = palabraActual.length();
            if (tamano > 5) {
                contador++;
            }
        }

        System.out.println("Palabras de mas de 5 caracteres: " + contador);

     
    3. Count words that contain the letter "a"
    
    1. Store several words in an ArrayList
    2. Count how many words contain the letter "a";
         
        ArrayList<String> words = new ArrayList();
        words.add("JavaScript");
        words.add("Casa");
        words.add("Java");
        words.add("Spider-Man");
        words.add("HOLA");
        words.add("Estres");
        
        int contador = 0;
        
        for (int i = 0; i < words.size(); i++) {
            String palabraActual = words.get(i);
            String palabraActualLowered = palabraActual.toLowerCase();
            
            if(palabraActualLowered.contains("a")){
                contador++;
            }
        }
        
        System.out.println("Palabras con a: " + contador);
        
        9. Insert element in sorted list
        rules
        Insert a number while keeping the list sorted.
        
        ejemplo:
        [5,10,15,20]
        insert 12
        
        [5,10,12,15,20]
        
         */
        ArrayList<Integer> numbers = new ArrayList();
        numbers.add(5);
        numbers.add(10);
        numbers.add(15);
        numbers.add(20);
        
        int numeroInsertar = 12;
        for (int i = 0; i < numbers.size(); i++) {
            int actual = numbers.get(i);
            if(numeroInsertar < actual ){
                numbers.add(i,numeroInsertar);
                break;
            }
        }
        
        System.out.println("Numeros: " + numbers);
    }
}
