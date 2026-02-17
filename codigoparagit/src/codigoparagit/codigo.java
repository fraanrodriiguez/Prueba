package codigoparagit;

import java.io.*;

public class codigo {

    public static void main(String[] args) {
        FileReader archivo1;
        BufferedReader entrada1;
        String linea;
        double suma = 0;
        int contador = 0;
        try {
            archivo1 = new FileReader ("/home/alumno/Downloads/entrada1.txt");
            entrada1 = new BufferedReader(archivo1);
            
            while ((linea = entrada1.readLine()) != null) {
                if (!linea.isEmpty()) {
                    double numero = Double.parseDouble(linea);
                    suma += numero;
                    contador++;
                }
            }
            archivo1.close();
            entrada1.close();
            
        } catch (IOException ex) {
            System.out.println("Archivo no encontrado");
        }
        System.out.println("La suma total es: " +  suma);
        System.out.println("El promedio es: "  + suma/contador);
    }  
}
