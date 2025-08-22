import java.util.HashMap;
import java.util.Scanner;
import ciudad.Ciudad;
import controladoresArchivos.CargaDatos;
import controladoresArchivos.RegistroOperaciones;
import entradaDatos.EntradaDatosCiudad;
import entradaDatos.EntradaDatosTuberia;
import estructuras.diccionario.Diccionario;
import estructuras.digrafoEtiquetado.DigrafoEtiq;
import estructuras.linealesDinamicas.Lista;
import tuberia.ClaveTuberia;
import tuberia.Tuberia;

public class TransporteDeAgua {
    public static void mostrarMenu(){
        System.out.println("\nIngresar una opcion");
        System.out.println("1. Nueva ciudad");
        System.out.println("2. Eliminar una ciudad");
        System.out.println("3. Modificar una ciudad");
        System.out.println("4. Modificar o cargar para una ciudad la cantidad de habitantes por meses para un año");
        System.out.println("5. Nueva tuberia");
        System.out.println("6. Eliminar tuberia");
        System.out.println("7. Modificar tuberia");
        System.out.println("8. Consultas sobre ciudades");
        System.out.println("9. Consultas sobre transporte de agua");
        System.out.println("10. Mostrar sistema");
        System.out.println("0. Salir");
    }

    public static void consultaTransporteDeAgua(Scanner sc, Diccionario ciudades, DigrafoEtiq mapa, HashMap mapeoATuberia){
        Ciudad ciudadOrigen, ciudadDestino;
        int eleccion;
        boolean ejecutar;
        Lista camino;

        System.out.println("Ingresar la ciudad origen");
        ciudadOrigen = EntradaDatosCiudad.solicitarYObtenerCiudad(sc, ciudades);

        if(ciudadOrigen != null){
            System.out.println("Ingresar la ciudad destino");
            ciudadDestino = EntradaDatosCiudad.solicitarYObtenerCiudad(sc, ciudades);

            if(ciudadDestino != null){
                System.out.println("\nMostrar el camino de origen a destino y su estado, donde el camino:");
                System.out.println("1. Tenga la tuberia con el menor caudal máximo de todos los posibles caminos");
                System.out.println("2. Pase por la minima cantidad de ciudades");
                System.out.println("0. Salir");

                ejecutar = true;
                while (ejecutar) {
                    eleccion = sc.nextInt();
                    
                    switch (eleccion) {
                        case 1:
                            camino = mapa.caminoConMenorEtiqueta(ciudadOrigen.getNomenclatura(), ciudadDestino.getNomenclatura());
                            mostrarCaminoYEstado(camino, mapeoATuberia);
                            RegistroOperaciones.escribir("Se consultó por el camino que tenga la tuberia con el menor caudal máximo de todos los posibles caminos desde "+ciudadOrigen.getNombre()+" hasta "+ciudadDestino.getNombre());
                            ejecutar = false;
                            break;
                        case 2:
                            camino = mapa.caminoMasCorto(ciudadOrigen.getNomenclatura(), ciudadDestino.getNomenclatura());
                            mostrarCaminoYEstado(camino, mapeoATuberia);
                            RegistroOperaciones.escribir("Se consultó por el camino que pasa por la mínima cantidad de ciudades desde "+ciudadOrigen.getNombre()+" hasta "+ciudadDestino.getNombre());
                            ejecutar = false;
                            break;
                        case 3: 
                            ejecutar = false;
                            break;
                        default:
                            System.out.println("Ingresar una opción válida");
                            break;
                    }
                }
            }else{
                System.out.println("La ciudad destino no existe");
            }
        }else{
            System.out.println("La ciudad origen no existe");
        }
    }

    public static void mostrarCaminoYEstado(Lista camino, HashMap mapeoATuberia){
        String estado;

        if(!camino.esVacia()){
            estado = verificarEstadoCamino(camino, mapeoATuberia);
            System.out.println("Camino: "+camino.toString()+", Estado: "+estado);
        }else{
            System.out.println("No existe un camino");
        }
    }

    public static String verificarEstadoCamino(Lista camino, HashMap mapeoATuberia){
        String nomOrigen, nomDestino, estadoTub;
        ClaveTuberia clave;
        int i=1;
        String estadoCamino = null;
        Tuberia tuberia;
        boolean seguir = true;

        //Recorro toda la lista que contiene el camino hasta terminarla o que el booleano cambie de valor
        while(i < camino.longitud() && seguir){
            nomOrigen = (String) camino.recuperar(i);
            nomDestino = (String) camino.recuperar(i+1);
            
            //Tomo de a 2 ciudades y busco la tuberia que las conecta, luego obtengo el estado y lo analizo
            clave = new ClaveTuberia(nomOrigen, nomDestino);
            tuberia = (Tuberia) mapeoATuberia.get(clave);
            estadoTub = tuberia.getEstado();

            if(estadoTub.equals("En diseño")){
                estadoCamino = estadoTub;
                seguir = false;
                //ESCRIBIR COMENTARIO PARA ESTA LINEA
            }else if((estadoCamino == null) || (estadoCamino.equals("En reparación") && estadoTub.equals("Inactivo")) || (estadoCamino.equals("Activo") && !estadoTub.equals("Activo"))){
                estadoCamino = estadoTub;
            }
            
            i++;
        }

        return estadoCamino;
    }

    public static void main(String[] args) {
        int eleccion;
        Scanner sc = new Scanner(System.in);
        boolean ejecutar = true;
        //Estructuras utilizadas para la implementacion del proyecto
        Diccionario ciudades = new Diccionario();
        DigrafoEtiq mapa = new DigrafoEtiq();
        HashMap<ClaveTuberia, Tuberia> mapeoATuberia = new HashMap<>();

        //PRECARGA DE LOS .TXT ES LAS ESTRUCTURAS CREADAS
        CargaDatos.cargarCiudades(ciudades, mapa);
        CargaDatos.cargarTuberias(mapeoATuberia, mapa);
        RegistroOperaciones.escribir("Carga inicial del sistema terminada");
        RegistroOperaciones.escribirSistema(ciudades, mapa, mapeoATuberia);
        
        while (ejecutar) {
            mostrarMenu();
            eleccion = sc.nextInt();
            sc.nextLine(); // Se agrega por si hay a continuacion un nextLine por un problema del scanner del nextInt con el salto de linea
            
            switch (eleccion) {
                case 1:
                    EntradaDatosCiudad.nueva(sc, ciudades, mapa);
                    break;
                case 2:
                    EntradaDatosCiudad.eliminar(sc, ciudades, mapa, mapeoATuberia);
                    break;
                case 3:
                    EntradaDatosCiudad.modificar(sc, ciudades);
                    break;
                case 4:
                    EntradaDatosCiudad.cargarCantHabitantesEnAnio(sc, ciudades);
                    break;
                case 5:
                    EntradaDatosTuberia.nueva(sc, mapa, mapeoATuberia, ciudades);
                    break;
                case 6:
                    EntradaDatosTuberia.eliminar(sc, mapa, mapeoATuberia, ciudades);
                    break;
                case 7:
                    EntradaDatosTuberia.modificar(sc, mapeoATuberia, ciudades, mapa);
                    break;
                case 8:

                    EntradaDatosCiudad.consulta(sc, ciudades);
                    break;
                case 9:         
                    consultaTransporteDeAgua(sc, ciudades, mapa, mapeoATuberia);
                    break;
                case 10:
                    System.out.println(ciudades.toString());
                    System.out.println(mapa.toString());
                    System.out.println(mapeoATuberia.toString());
                    break;
                case 0:
                    ejecutar = false;
                    break;  
                default:
                    System.out.println("Opción inválida");
                    break;
            }
        }
        
        RegistroOperaciones.escribir("Ejecución del sistema terminada");
        RegistroOperaciones.escribirSistema(ciudades, mapa, mapeoATuberia);

        sc.close();        
    }
}
