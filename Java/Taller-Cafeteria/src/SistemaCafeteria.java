public class Ejercicio2 {

    public static void main(String[] args) {

        double subtotal = 42500;
        double porcentajeDescuento = 0.15;

        boolean aplicaDescuento = subtotal > 30000;

        double descuento = subtotal * porcentajeDescuento;

        double totalPagar = subtotal - descuento;

        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Descuento: $%.2f%n", descuento);
        System.out.printf("Total a pagar: $%.2f%n", totalPagar);
        System.out.printf("¿Aplica descuento?: %b%n", aplicaDescuento);

    }

}