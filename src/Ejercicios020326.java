/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abraham
 */
public class Ejercicios020326 {
    public static void main(String[] args) {
        //ACTIVIDADES
        /*1. Para tener un crédito se necesita un ingreso mensual mínimo de 8000 pesos 
        Tu porcentaje de deuda debe ser menor de 0.4
        Tu promedio del crédito debe ser mayor igual a 650
        Debe imprimir la palabra aprobado o rechazado según sea el caso
        */
        double ingreso = 8000;
        double deuda = 1000;
        double creditoPromedio = 680;
        double porcentajeDeuda = deuda/ingreso;
        boolean credito = (porcentajeDeuda < 0.4 && creditoPromedio >= 650 && ingreso>=8000);
        System.out.println("Credito " + (credito ? "Aprobado" : "Rechazado"));
        
        /*2. Calcular precio final del producto
        2.1 Condiciones para descuento: si el usuario es premium y compra >1000 pesos
        2.1 Se hace un descuento de 20%
        2.2 Si la compra es mayor a 1000 pesos tienes un descuento de 10%
        2.3 Si tienes un cupón válido se agrega un descuento adicional de 5%
        2.4 El precio final NO puede ser negativo
        */
        double totalCompra = 1200;
        boolean esPremium = true;
        boolean cuponValido = false;
        
        double descuento = (esPremium && totalCompra>1000) ? 0.20 : (totalCompra>1000) ? 0.10 : 0.0;
        descuento = cuponValido ? (descuento + 0.05) : descuento;
        
        double precioFinal = totalCompra - (totalCompra * descuento);
        precioFinal = (precioFinal < 0) ? 0 : precioFinal;
        
        System.out.println("Precio final: " + precioFinal);
        
        /*3. Aprovechamiento de área de ventas
        En una empresa se les da bono mensual de ventas al personal dependiendo lo siguiente:
        Tiene que haber vendido mayor o igual a 10,000 pesos y tener una calificación
        Mayor o igual a 4.5
        O sus ventas tienen que ser mayor o igual a 15,000
        */
        double totalVentas = 15000; 
        double calificacion = 4.5;
        boolean recibeBono = (totalVentas >= 10000 && calificacion >= 4.5) || totalVentas >= 15000;
        System.out.println("¿Recibe bono mensual? " + (recibeBono==true ? "Si" : "No"));
    }
}
