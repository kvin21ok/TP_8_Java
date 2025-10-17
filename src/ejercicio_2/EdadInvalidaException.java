package ejercicio_2;

/**
 *
 * @author Kevin Gastaldello
 */
public class EdadInvalidaException extends Exception{
    
    public EdadInvalidaException(int edad){
        super(generarMensaje(edad));
    }
    
    private static String generarMensaje(int edad){
        if(edad < 0 || edad > 120){
            return "Edad invalida";
        }
        return null;
    }

}
