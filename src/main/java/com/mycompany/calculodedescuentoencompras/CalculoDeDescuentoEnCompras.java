/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodedescuentoencompras;

/**
 *
 * @author tech
 */
public class CalculoDeDescuentoEnCompras {
    
    // Función que calcula el descuento
    public static double calcular_descuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }

    // Sobrecarga: función con porcentaje por defecto (10%)
    public static double calcular_descuento(double montoTotal) {
        return calcular_descuento(montoTotal, 10);
    }

    public static void main(String[] args) {
        // Primera llamada: usando solo el monto total (usa 10% por defecto)
        double monto1 = 200.0;
        double descuento1 = calcular_descuento(monto1);
        double total1 = monto1 - descuento1;

        System.out.println("=== Primera Compra ===");
        System.out.println("Monto total: $" + monto1);
        System.out.println("Descuento aplicado: $" + descuento1);
        System.out.println("Monto final a pagar: $" + total1);
        System.out.println();

        // Segunda llamada: usando monto total y porcentaje diferente
        double monto2 = 500.0;
        double porcentaje2 = 20;
        double descuento2 = calcular_descuento(monto2, porcentaje2);
        double total2 = monto2 - descuento2;

        System.out.println("=== Segunda Compra ===");
        System.out.println("Monto total: $" + monto2);
        System.out.println("Descuento aplicado (" + porcentaje2 + "%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + total2);
    }
}
   
