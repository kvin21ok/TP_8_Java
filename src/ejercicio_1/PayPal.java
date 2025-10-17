package ejercicio_1;

/**
 *
 * @author Kevin Gastaldello
 */
public class PayPal implements PagoConDescuento{
    
    private Cliente cliente;
    private double porcentajeDescuento;
    
    public PayPal(Cliente cliente, double porcentajeDescuento){
        this.cliente = cliente;
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    @Override
    public double aplicarDescuento(double porcentaje){
        System.out.println("Un descuento del %" +porcentaje +" será aplicado usando PayPal a " +cliente.getNombre());
        return porcentaje / 100.00;
    }
    
    @Override
    public void procesarPago(double monto){
        double totalConDescuento = monto - (monto * aplicarDescuento(porcentajeDescuento));
        System.out.println("Procesando un pago de $" +totalConDescuento +" (%" +porcentajeDescuento + " de descuento aplicado) con cuenta PayPal: " +cliente.getEmail());
    }

}
