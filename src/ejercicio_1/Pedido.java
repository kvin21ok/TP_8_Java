package ejercicio_1;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Kevin Gastaldello
 */
public class Pedido implements Pagable{
    
    private List<Producto> productos;
    private String estado;
    private Notificable cliente;
    
    public Pedido(Notificable cliente){
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
        this.cliente = cliente;
    }
    
    public void agregarProducto(Producto producto){
        productos.add(producto);
    }
    
    public void cambiarEstado(String nuevoEstado){
        this.estado = nuevoEstado;
        cliente.notificar("El estado del pedido cambio a: " +nuevoEstado);
    }
    
    //implementacion de Pagable
    @Override
    public double calcularTotal(){
        double total = 0;
        for (Producto p: productos){
            total += p.calcularTotal();
        }
        return total;
    }
    
    //getters
    public String getEstado(){
        return estado;
    }
    public List<Producto> getProductos(){
        return productos;
    }

}
