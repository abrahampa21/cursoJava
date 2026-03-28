import java.util.ArrayList;

/**
 *
 * @author Abraham
 */
public class clase240326 {

    public static void main(String[] args) {

        ejemploDepositosBanco();
        ejemploInventario();
        ejemploLogin();

    }

    public static void ejemploLogin() {
        //Ejercicio 3 - login
        //Se busca validar una contraseña
        //La contraseña debe tener un mínimo de 8 caracteres
        //La contraseña debe incluir un número
        String password = "LaSuperContrasena2";
        String password2 = "Holaa";

        boolean passwordIsLongEnough =isLongEnough(password);
        boolean passwordHasNumber = hasNumber(password);
        boolean passwordIsValid = passwordIsLongEnough && passwordHasNumber;
        System.out.println("Contrasena 1 es " + (passwordIsValid ? " válida" : " inválida"));

        boolean password2IsLongEnough =isLongEnough(password2);
        boolean password2HasNumber = hasNumber(password2);
        boolean password2IsValid = password2IsLongEnough && password2HasNumber;
        System.out.println("Contrasena 2 es " + (password2IsValid ? " válida" : " NO es válida"));
    }

    public static boolean isLongEnough(String password){
        return password.length() >= 8;
    }

    public static boolean hasNumber(String password){
        for(char c : password.toCharArray()){
            if(Character.isDigit(c)){
                return true;
            }
        };
        return false;
    }

    public static void ejemploDepositosBanco() {
        // Ejemplo 1
        // Definir un ArrayList de depósitos bancarios, de tipo Double
        // Encontrar la cantidad total de dinero y el promedio de los depósitos
        ArrayList<Double> depositos = new ArrayList<Double>();
        depositos.add(1100.0);
        depositos.add(650.0);
        depositos.add(1500.0);
        depositos.add(2000.0);
        depositos.add(890.0);
        depositos.add(460.0);

        double total = total(depositos);
        double promedio = promedio(total, depositos.size());

        System.out.println("El total de dinero es: " + total);
        System.out.println("El promedio de los depósitos es: " + promedio);
    }

    public static double total(ArrayList<Double> depositos) {
        double total = 0.0;
        for (Double deposito : depositos) {
            total += deposito;
        }
        return total;
    }

    public static double promedio(double total, int cantidadElementos) {
        return total / cantidadElementos;
    }

    public static void ejemploInventario() {
        // Ejemplo 2
        // Definir un ArrayList de precios de productos en inventario, tipo double
        // Se desea conocer el total en valor de los productos
        // Se desea conocer el producto con mayor precio
        // Se desea conocer el producto con menor precio

        ArrayList<Double> preciosProductos = new ArrayList<Double>();
        preciosProductos.add(1100.0);
        preciosProductos.add(650.0);
        preciosProductos.add(1500.0);
        preciosProductos.add(2000.0);
        preciosProductos.add(890.0);
        preciosProductos.add(460.0);

        double total = totalProductos(preciosProductos);
        double maxPrecio = precioMaximo(preciosProductos);
        double minPrecio = precioMinimo(preciosProductos);
        imprimirDatos(total, maxPrecio, minPrecio);
    }

    public static void imprimirDatos(double total, double maxPrecio, double minPrecio) {
        System.out.println("El total es: " + total);
        System.out.println("Producto con mayor precio es: " + maxPrecio);
        System.out.println("Producto con menor precio es: " + minPrecio);
    }

    public static double totalProductos(ArrayList<Double> precios) {
        double total = 0.0;
        for (Double precio : precios) {
            total += precio;
        }
        return total;

    }

    public static double precioMaximo(ArrayList<Double> precios) {
        double mayor = Double.MIN_VALUE;
        for (double precio : precios) {
            if (precio > mayor) {
                mayor = precio;
            }
        }
        return mayor;
    }

    public static double precioMinimo(ArrayList<Double> precios) {
        double menor = Double.MAX_VALUE;
        for (double precio : precios) {
            if (precio < menor) {
                menor = precio;
            }
        }
        return menor;
    }
}
