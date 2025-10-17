package ejercicio_1;

/**
 *
 * @author Kevin Gastaldello
 */
public class TarjetaCredito implements Pago{
    
    private Cliente cliente;
    private String nroTarjeta;
    
    public TarjetaCredito(Cliente cliente, String nroTarjeta){
        this.cliente = cliente;
        this.nroTarjeta = nroTarjeta;
    }
    
    @Override
    public void procesarPago(double monto){
        System.out.println("Procesando pago. $" +monto + " con tarjeta nro " +nroTarjeta +". Titular: " +cliente.getNombre());
    }

}
