package ejercicio_2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Kevin Gastaldello
 */
public class Main {
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        /**
        //punto 1 division segura
        System.out.println("Division segura");
        try{
            System.out.println("Ingresar el dividendo: ");
            String dividendoTexto = sc.nextLine();
            int dividendo = Integer.parseInt(dividendoTexto);
            
            System.out.println("Ingresar el divisor: ");
            String divisorTexto = sc.nextLine();
            int divisor = Integer.parseInt(divisorTexto);
            
            int resultado = dividendo / divisor;
            System.out.println("Resultado: " +resultado);
        } catch(ArithmeticException e){
            System.out.println("Error: no se puede dividir por 0");
        }
        System.out.println("-------------------------------------");
        
        //punto 2 coversion cadena numero
        System.out.println("Conversion cadena a numero");
        System.out.println("Ingrese un numero: ");
        String texto = sc.nextLine();
        try{
            int numero = Integer.parseInt(texto);
            System.out.println("Numero valido: " +numero);
        } catch(NumberFormatException e){
            System.out.println("Error: no es un numero valido");
        }
        System.out.println("-------------------------------------");
        
        //punto 3 lectura archivo
        System.out.println("Lectura de archivo");
        System.out.println("Ingrese el archivo a leer: ");
        String nombreArchivo = sc.nextLine();
        
        try{
            FileReader fr = new FileReader(nombreArchivo);
            BufferedReader br = new BufferedReader(fr);
            String linea;
            System.out.println("Contenido de archivo: ");
            while((linea = br.readLine()) != null){
                System.out.println(linea);
            }
            br.close();
        } catch(FileNotFoundException fnfe){
            System.out.println("El archivo no fue encontrado");
        } catch(IOException ioe){
            System.out.println("El archivo no puede ser leido");
        }
        System.out.println("-------------------------------------");
        
        //punto 4 excepcion personalizada
        System.out.println("Excepcion personalizada");
        System.out.println("Ingrese su edad: ");
        String edadTexto = sc.nextLine();
        int edad = Integer.parseInt(edadTexto);
        
        try{
            if(edad < 0 || edad > 120){
                throw new EdadInvalidaException(edad);
            }
            System.out.println("Edad valida: " +edad);
        } catch(EdadInvalidaException eie){
            System.out.println(eie.getMessage());
        }
        System.out.println("-------------------------------------");
        */
        //punto 5 try-with-resources
        System.out.println("Try - With - Resources");
        System.out.println("Ingrese el nombre del archivo a leer: ");
        String archivo = sc.nextLine();
        
        try(BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            System.out.println("Contenido: ");
            while((linea  = br.readLine()) != null){
                System.out.println(linea);
            }
        }catch(FileNotFoundException fnfe){
            System.out.println("Error: archivo no encontrado");
        }catch(IOException ioe){
            System.out.println("El archivo no puede ser leido");
        }
        System.out.println("-------------------------------------");
        
        sc.close();
    }

}
