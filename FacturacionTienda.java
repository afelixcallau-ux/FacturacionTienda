/**
 * Calcula el importe final de las compras de una tienda.
 *
 * @author Adrian
 * @version 1.0
 */
public final class  FacturacionTienda {

    /** Precio usado en la prueba.
    */
    private static final double PRECIO_PRUEBA = 100.0;

    /** Multiplicador del IVA (21%).
    */


    private static final double IVA = 1.21;


    /** recargos porenvio urgente a domicilio.
    */


    private static final double RECARGO_ENVIO = 4.95;

    /** Descuneto aplicado a jubilados (15%).
     */

    private static final double DESCUENTO_JUBILADO = 0.15;

    /** Descuento aplicado a estudiantes (10%).
    */
    private static final double DESCUENTO_ESTUDIANTE = 0.10;

    private  FacturacionTienda() {
        }


      /**
     * Punto de entrada del programa.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(final String[] args) {
        // Prueba de funcionamiento:
        // precioBase = 100.0, unidades = 2,
        // tipoCliente = 1 (estudiante), conEnvio = true
        double resultado = calcularImporteTotal(PRECIO_PRUEBA, 2, 1, true);
        System.out.println("Importe total a pagar: " + resultado);
    }

        /**
     * Calcula el importe total aplicando descuento, envío e IVA.
     *
     * @param precioBase  precio de una unidad
     * @param unidades    número de unidades
     * @param tipoCliente 1 = estudiante, 2 = jubilado
     * @param conEnvio    true si lleva envío urgente
     * @return importe total con IVA
     */

    public static double calcularImporteTotal(final double precioBase,
        final int unidades, final int tipoCliente, final  boolean conEnvio) {
        double subtotal = precioBase * unidades;

        // Descuento según tipo de cliente: 1 = Estudiante (10%),
        // 2 = Jubilado (15%)
        subtotal = aplicarDescuento(tipoCliente, subtotal);

        // Recargo por gastos de envío urgente a domicilio
        subtotal = aplicarRecargoEnvio(conEnvio, subtotal);

        // Impuesto general indirecto (IVA 21%)
        double total = subtotal * IVA;

        return total;
    }

    private static double aplicarRecargoEnvio(final boolean conEnvio,
            final double subtotal) {
        if (conEnvio) {
            return subtotal + RECARGO_ENVIO;
        }
        return subtotal;
    }

      private static double aplicarDescuento(final int tipoCliente,
            final double subtotal) {
        if (tipoCliente == 1) {
            return subtotal - (subtotal * DESCUENTO_ESTUDIANTE);
        } else if (tipoCliente == 2) {
            return subtotal - (subtotal * DESCUENTO_JUBILADO);
        } else if (tipoCliente == 3) {
            return subtotal - (subtotal * 0.12);
        } else if (tipoCliente == 4) {
            return subtotal - (subtotal * 0.20);
        }
        return subtotal;
    }
}
