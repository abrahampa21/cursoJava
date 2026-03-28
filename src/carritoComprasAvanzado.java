/*
4. Sistema de carrito de compras avanzado
Crear un menu para un carrito de compras. El siguiente ejercicio debe contar
con un arraylist para los nombres de productos y otro arraylist para los precios
de los productos.

ArrayList<String> productNames;
ArrayList<Double> productPrices;
El index identifica a cada producto con su precio:
-> Index 0 = "Laptop" -> 1500.0
-> Index 1 = "Mouse" -> 300.0

Por lo que deben crear dos arrays para saber el estado del carrito.
Uno para nombres de producto y otro de precios.

Acciones que debe tener:
1. Ver Productos(con sus precios y su "id"(index))
2. Agregar producto a carrito (mediante su id o index)
3. Eliminar producto (imprimir si se eliminó correctamente o no)
4. Ver carrito (Imprimir los productos con sus precios)
5. Ver costo total del carrito
6. Limpiar carrito
7. Mostrar producto más caro del carrito
*/

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class carritoComprasAvanzado {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;
        ArrayList<String> productNames = new ArrayList<>();
        ArrayList<Double> productPrices = new ArrayList<>();
        ArrayList<String> cartShopping = new ArrayList<>();
        ArrayList<Double> cartShoppingPrices = new ArrayList<>();

        // Products
        productNames.add("Iphone 10 Pro Max");
        productNames.add("Laptop HP 245");
        productNames.add("Straps");
        productNames.add("Ambient lamp");
        productNames.add("Tattoo Machine");

        // Prices
        productPrices.add(20000.0);
        productPrices.add(17650.0);
        productPrices.add(150.0);
        productPrices.add(250.0);
        productPrices.add(780.0);

        do {
            System.out.println(":::MENU:::");
            System.out.println("1. Ver productos");
            System.out.println("2. Agregar producto a carrito");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Ver carrito");
            System.out.println("5. Ver costo total del carrito");
            System.out.println("6. Limpiar carrito");
            System.out.println("7. Mostrar producto más caro del carrito");
            System.out.print("Introduce una opción: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    showProducts(productNames, productPrices);
                    break;
                case 2:
                    addProducts(cartShopping, input, cartShoppingPrices, productNames, productPrices);
                    break;
                case 3:
                case 4:
                    showCartShopping(cartShopping, cartShoppingPrices);
                    break;
                case 5:
                case 6:
                case 7:
                default:
                    System.out.println("Opción no válida");
                    break;

            }

        } while (option >= 1 && option <= 7);

        input.close();

    }

    // Show products of the store
    public static void showProducts(ArrayList<String> productNames, ArrayList<Double> productPrices) {
        System.out.println();
        for (int i = 0; i < productNames.size(); i++) {
            System.out.println(productNames.get(i) + ": $" + productPrices.get(i));
        }
        System.out.println();
    }

    // Adding products to the shopping cart
    public static void addProducts(ArrayList<String> cartShopping, Scanner input, ArrayList<Double> cartShoppingPrices,
            ArrayList<String> productNames, ArrayList<Double> productPrices) {
        String newProduct;
        char optionNewProduct;

        do {
            input.nextLine();
            System.out.print("\n¿Que producto quieres agregar?: ");
            newProduct = input.nextLine();

            int productIndex = -1;
            for (int i = 0; i < productNames.size(); i++) {
                if (productNames.get(i).equalsIgnoreCase(newProduct)) {
                    productIndex = i;
                    break;
                }
            }

            if (productIndex != -1) {
                cartShopping.add(productNames.get(productIndex));
                cartShoppingPrices.add(productPrices.get(productIndex));
                System.out.println("Producto agregado correctamente.\n");
            } else {
                System.out.println("Producto no encontrado.\n");
            }

            System.out.print("¿Deseas agregar un nuevo producto?(S/N): ");
            optionNewProduct = input.next().toUpperCase().charAt(0);
        } while (optionNewProduct == 'S');
    }

    public static void showCartShopping(ArrayList<String> cartShopping, ArrayList<Double> cartShoppingPrices) {
        System.out.println(":::CARRITO DE COMPRAS:::");
        for (int i = 0; i < cartShopping.size(); i++) {
            System.out.println(cartShopping.get(i) + " $" + cartShoppingPrices.get(i));
        }
        System.out.println();
    }
}
