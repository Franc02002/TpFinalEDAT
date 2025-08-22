package controladoresArchivos;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import estructuras.diccionario.Diccionario;
import estructuras.digrafoEtiquetado.DigrafoEtiq;

public class RegistroOperaciones {
    private static final String ruta = "src/archivos/operaciones.txt";
    private static final DateTimeFormatter formatoTimeStamp = DateTimeFormatter.ofPattern("(HH:mm - dd/MM/yyyy)");

    public static void escribirSistema(Diccionario ciudades, DigrafoEtiq mapa, HashMap mapeoATuberia){
        try {
            BufferedWriter bfWriter = new BufferedWriter(new FileWriter(ruta, true));
            String timestamp = LocalDateTime.now().format(formatoTimeStamp);

            bfWriter.write("Estado del sistema "+timestamp);
            bfWriter.newLine();
            bfWriter.write("Ciudades");
            bfWriter.newLine();
            bfWriter.write(ciudades.toString());
            bfWriter.newLine();
            
            bfWriter.write("Mapa");
            bfWriter.newLine();
            bfWriter.write(mapa.toString());
            bfWriter.newLine();
            
            bfWriter.write("Tuberias");
            bfWriter.newLine();
            bfWriter.write(mapeoATuberia.toString());
            bfWriter.newLine();
            
            bfWriter.close();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public static void escribir(String mensajeOperacion){
        try {
            BufferedWriter bfWriter = new BufferedWriter(new FileWriter(ruta, true)); // segundo parametro de FileWriter indica si se escribe al final del archivo
            String timestamp = LocalDateTime.now().format(formatoTimeStamp);

            bfWriter.newLine();
            bfWriter.write(mensajeOperacion+" "+timestamp);
            bfWriter.newLine();
            bfWriter.close();
        } catch (Exception e) {
            // TODO: handle exception
        }
    } 
}
