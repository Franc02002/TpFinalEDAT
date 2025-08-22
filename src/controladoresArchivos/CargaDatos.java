package controladoresArchivos;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

import ciudad.Ciudad;
import estructuras.diccionario.Diccionario;
import estructuras.digrafoEtiquetado.DigrafoEtiq;
import tuberia.ClaveTuberia;
import tuberia.Tuberia;

public class CargaDatos {
    private static String rutaBase = "src/archivos/pre-carga/";

    public static void cargarCiudades(Diccionario ciudades, DigrafoEtiq mapa){
        BufferedReader bufferCiudad; 
        String linea; 
        String[] datos = new String[4];
        Ciudad nuevaCiudad;
        
        try {
            bufferCiudad = new BufferedReader(new FileReader(rutaBase+"ciudades.txt"));
            linea = bufferCiudad.readLine();
            
            while (linea != null) {
                datos = linea.split(";");

                nuevaCiudad = new Ciudad(datos[0], datos[1], Double.parseDouble(datos[2]), Double.parseDouble(datos[3]));

                cargarHabitantes(nuevaCiudad);

                ciudades.insertar(nuevaCiudad.getNombre().toLowerCase(), nuevaCiudad);
                mapa.insertarVertice(nuevaCiudad.getNomenclatura());

                linea = bufferCiudad.readLine();
            }

            bufferCiudad.close();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public static void cargarCiudadesSoloGrafo(DigrafoEtiq mapa){
        BufferedReader bufferCiudad; 
        String linea; 
        String[] datos = new String[4];
        Ciudad nuevaCiudad;
        
        try {
            bufferCiudad = new BufferedReader(new FileReader(rutaBase+"ciudades.txt"));
            linea = bufferCiudad.readLine();
            
            while (linea != null) {
                datos = linea.split(";");

                nuevaCiudad = new Ciudad(datos[0], datos[1], Double.parseDouble(datos[2]), Double.parseDouble(datos[3]));

                mapa.insertarVertice(nuevaCiudad.getNomenclatura());

                linea = bufferCiudad.readLine();
            }

            bufferCiudad.close();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    private static void cargarHabitantes(Ciudad ciudad){
        try {
            BufferedReader br = new BufferedReader(new FileReader(rutaBase+"habitantes.txt"));
            String linea;
            int anio, contAnio = 1, contMes;
            int[] cantHabitantesPorMes;
            String[] lineaAnioMeses;

            // Se busca la ciudad
            do{
                linea = br.readLine();
            }while(linea != null && !linea.equals(ciudad.getNombre()));

            // Se leen los datos de la ciudad si se encontro
            while(linea != null && contAnio <= 10){
                linea = br.readLine();
                lineaAnioMeses = linea.split(";");
                cantHabitantesPorMes = new int[12];
                anio = Integer.parseInt(lineaAnioMeses[0]);

                for (contMes = 1; contMes < lineaAnioMeses.length; contMes++) {
                    cantHabitantesPorMes[contMes-1] = Integer.parseInt(lineaAnioMeses[contMes]);
                }

                ciudad.registrarCantHabitantesEnAnio(anio, cantHabitantesPorMes);
                contAnio++;
            }

            br.close();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public static void cargarTuberias(HashMap mapeoTub, DigrafoEtiq mapa) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaBase+"tuberias.txt"))){
            String linea;
            while ((linea = br.readLine()) != null) {
                // Formato esperado: NE3001-SO3004;100000;20000;600;Activo
                String[] partes = linea.split(";");
                String[] ciudades = partes[0].split("-");

                String origen = ciudades[0];
                String destino = ciudades[1];
                double caudalMax = Double.parseDouble(partes[1]);
                double caudalMin = Double.parseDouble(partes[2]);
                double diametro = Double.parseDouble(partes[3]);
                String estado = partes[4];

                ClaveTuberia clave = new ClaveTuberia(origen, destino);
                Tuberia tuberia = new Tuberia(caudalMax, caudalMin, diametro, estado, origen, destino);

                mapeoTub.put(clave, tuberia);
                mapa.insertarArco(origen, destino, caudalMax);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

     public static void cargarTuberiasSoloGrafo(DigrafoEtiq mapa) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaBase+"tuberias.txt"))){
            String linea;
            while ((linea = br.readLine()) != null) {
                // Formato esperado: NE3001-SO3004;100000;20000;600;Activo
                String[] partes = linea.split(";");
                String[] ciudades = partes[0].split("-");

                String origen = ciudades[0];
                String destino = ciudades[1];
                double caudalMax = Double.parseDouble(partes[1]);
                double caudalMin = Double.parseDouble(partes[2]);
                double diametro = Double.parseDouble(partes[3]);
                String estado = partes[4];
            
                mapa.insertarArco(origen, destino, caudalMax);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
