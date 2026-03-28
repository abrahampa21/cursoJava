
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
public class clase170326 {

    public static void main(String[] args) {
        /*ArrayList
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList();
        
        for(int i=0;i<10;i++){
            System.out.println("Ingresa número");
            numeros.add(input.nextInt());
        }
        
        while(true){
            System.out.println("Ingresa número (-1 para detenerse)");
            int num = input.nextInt();
            
            if(num == -1){
                return;
            }
            numeros.add(num);
        }
         */

 /*2. Agregar un elemento a un array lleno
        //Arreglos primitivos
        int[] numeros2 = {10,20,30,40,50};
        int[] nuevosNumeros = new int[numeros2.length+1];
        
        for (int i = 0; i < numeros2.length; i++) {
            nuevosNumeros[i] = numeros2[i];
        }
        
        nuevosNumeros[5] = 60;
        
        //Con ArrayList
        ArrayList<Integer> numeros3 = new ArrayList();
        numeros3.add(10);    
        numeros3.add(20);
        numeros3.add(30);
        numeros3.add(40);
        numeros3.add(50);

        //Nuevo número
        numeros3.add(60);
         */
 /*3.Eliminar un elemento
        Remover el número 30 de la colección
         
        int[] eliminarNumerosArray = {10, 20, 30, 40, 50};
        int indexToRemove = 2;

        for (int i = indexToRemove; i < eliminarNumerosArray.length - 1; i++) {
            eliminarNumerosArray[i] = eliminarNumerosArray[i + 1];

        }
        
        System.out.println("Eliminar elemento del array " + eliminarNumerosArray);
        
        for (int i = 0; i < eliminarNumerosArray.length; i++) {
            System.out.println("Arreglo: " + eliminarNumerosArray[i]);
        }
        
         */
 /*Con Array List
        ArrayList<Integer> numerosList = new ArrayList();
        numerosList.add(10);
        numerosList.add(20);
        numerosList.add(30);
        numerosList.remove(1);
        
        System.out.println("Números list: " + numerosList);
         */
 /*
    4. Agregar un elemento en el medio de la colección
    
 Agregar 25 entre 20 y 30
 
 Con array debes cambiar todo y ademas el array debe tener un espacio extra

         */
 /*
        int[] numeros = {10, 20, 30, 40};
        for (int i = numeros.length - 1; i > 1; i--) {
            numeros[i] = numeros[i - 1];
        }

        numeros[2] = 25;
        System.out.println("Agregar elemento en medio");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Array: " + numeros[i]);
        }

        //Con ArrayList
        ArrayList<Integer> numeros1 = new ArrayList();
        numeros1.add(10);
        numeros1.add(20);
        //25
        numeros1.add(30);
        numeros1.add(40);
        
        numeros1.add(2,25);
        System.out.println("Agregar 25 en medio" + numeros1);
        
        //5. Registro del tamaño actual
        //Manualmente debes llevar la cuenta de los elementos usados
         */
 /*
        int[] numbers123 = new int[10];

        int count = 0;

        numbers123[count++] = 10;
        numbers123[count++] = 20;
        numbers123[count++] = 30;

        System.out.println("Length: " + numbers123.length);
        System.out.println("Size " + count);

        //Con ArrayList
        ArrayList<Integer> tamanoLista = new ArrayList();
        tamanoLista.add(10);
        tamanoLista.add(20);
        tamanoLista.add(30);

        int tamano = tamanoLista.size();
         */
 /*
 4. Sistema de carrito 
 Crear un ArrayList<String> llamado cart o carro
 Permitir al usuario elegir entre: Agregar un producto, eliminar un producto
 Ver carrito
 Usar un menu con un ciclo (while o do while)
 
Ejemplo de Menu
 1. Agregar un producto
 2. Eliminar un producto
 3. Ver carrito
 4. Salir
 
 Ejemplo
Carrito:
-Leche
-Pan
-Galletas
         */
        Scanner input = new Scanner(System.in);
        ArrayList<String> cartShopping = new ArrayList();
        int option = 0;

        do {
            System.out.println("Menu: ");
            System.out.println("1. Agregar un producto");
            System.out.println("2. Eliminar un producto");
            System.out.println("3. Ver carrito");
            System.out.println("4. Salir");
            System.out.print("Introduce una opción: ");
            option = input.nextInt();

            if (option < 1 || option > 4) {
                System.out.println("Opción no válida, digite otra");
                continue;
            }

            switch (option) {
                case 1:
                    String product;
                    char productOption;

                    do {
                        System.out.print("¿Qué producto quieres agregar?: ");
                        product = input.next();
                        cartShopping.add(product);

                        System.out.print("¿Deseas agregar otro?(S/N): ");
                        productOption = input.next().toUpperCase().charAt(0);
                    } while (productOption == 'S');
                    break;
                case 2:
                    String removeProduct;
                    char removeOption;
                    cartShopping.replaceAll(String::toUpperCase);

                    do {
                        System.out.print("¿Qué producto deseas eliminar?: ");
                        removeProduct = input.next().toUpperCase();
                        
                        System.out.println(cartShopping.remove(removeProduct) ? "Producto eliminado" : "El producto no está en el carrito");
                        
                        System.out.print("¿Deseas eliminar otro?(S/N): ");
                        removeOption = input.next().toUpperCase().charAt(0);
                    } while (removeOption == 'S');
                    
                    break;
                case 3:
                    System.out.println("Carrito de compras " + cartShopping);
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opción no válida, digite otra");
                    break;
            }
        } while (option != 4);

        System.out.println("Saliste del programa!");
    }
}
