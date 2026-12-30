package contable;

public class Facturacion {

    public static double calcular(double subtotal, double descuento) {
        double baseImponible = subtotal - descuento;
        return baseImponible + baseImponible * 0.15;
    }
}
