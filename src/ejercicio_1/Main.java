package ejercicio_1;

/**
 *
 * @author Kevin Gastaldello
 */
public class Main {
    
    public static void main(String[] args){
        
        //creo un cliente
        Cliente cliente1 = new Cliente("Kevin", "kevin.21@gmail.com");
        
        //creo un pedido y se lo asocio al cliente
        Pedido pedido = new Pedido(cliente1);
        
        //agrego productos al pedido
        pedido.agregarProducto(new Producto("TV", 1500000));
        pedido.agregarProducto(new Producto("PS5", 950000));
        pedido.agregarProducto(new Producto("Teclado Gaming", 475000));
        
        //muestro el total del pedido
        double total = pedido.calcularTotal();
        System.out.println("Total del pedido de " +cliente1.getNombre() +" es de $" +total);
        
        //pago con tarjeta
        Pago tarjeta = new TarjetaCredito(cliente1, "1234-4321-9876-6789");
        tarjeta.procesarPago(pedido.calcularTotal());
        
        //hago el pago con PayPal, aplico un %25 de descuento
        PayPal paypal1 = new PayPal(cliente1, 25.0);
        paypal1.procesarPago(total);
        
        //cambio el estado del pedido y notifico al cliente
        pedido.cambiarEstado("Enviado!");
        
    }

}
