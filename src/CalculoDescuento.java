
// CALCULO DESCUENTO: calcula el precio final aplicando un descuento del 10% (por defecto) y un descuento del 15% (aplicado)
public class CalculoDescuento {

    // Método con dos parámetros: montoTotal y calcularPorcentaje
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }

    // Método sobrecargado: solo recibe monto y aplica 10% por defecto
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10);
    }

    public static void main(String[] args) {
        // Ejemplo 1: usando el descuento por defecto (10%)
        double monto1 = 456.0;  
        double descuento1 = calcularDescuento(monto1);
        double total1 = monto1 - descuento1;
        System.out.println("Monto: $" + monto1);
        System.out.println("Descuento (10%): $" + descuento1);
        System.out.println("Total a pagar: $" + total1);

        System.out.println("");
 
        // Ejemplo 2: usando un descuento del 15%
        double monto2 = 698.0; 
        double descuento2 = calcularDescuento(monto2, 15);
        double total2 = monto2 - descuento2;
        System.out.println("Monto: $" + monto2);
        System.out.println("Descuento (15%): $" + descuento2);
        System.out.println("Total a pagar: $" + total2);
    }
}
