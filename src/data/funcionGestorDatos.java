package data;

import model.objetoFormatoTour;
import java.io.File;
import java.util.*;

public class funcionGestorDatos {//Clase que contiene la funcionalidad del proyecto
    public ArrayList<objetoFormatoTour> cargarTours(String rutaArchivo){
        ArrayList<objetoFormatoTour> lista = new ArrayList<>();

        try{
            File archivo = new File(rutaArchivo);//Ayuda a localizar el archivo
            Scanner lector = new Scanner(archivo);//Crea el obj Scanner que ayuda a leer el archivo

            while(lector.hasNextLine()){
                String linea = lector.nextLine();//Lee linea a linea
                String [] partes = linea.split(";");//Se salta el ; para otorgarle un []
                if (partes.length == 3){
                    String nombre = partes[0];
                    String tipo = partes[1];
                    int precio = Integer.parseInt(partes[2]);
                    lista.add(new objetoFormatoTour(nombre, tipo, precio));
                }
            }
            lector.close();
        } catch (Exception e) {
            System.out.println("Error al cargar los datos del archivo" + e.getMessage());//En caso de haber algun error con el .txt
        }
        return lista;
    }
}
