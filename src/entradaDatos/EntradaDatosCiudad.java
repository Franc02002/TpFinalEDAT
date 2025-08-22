package entradaDatos;
import java.util.HashMap;
import java.util.Scanner;
import ciudad.Ciudad;
import ciudad.VolumenCiudad;
import controladoresArchivos.RegistroOperaciones;
import estructuras.Heap.HeapMax;
import estructuras.diccionario.Diccionario;
import estructuras.digrafoEtiquetado.DigrafoEtiq;
import estructuras.linealesDinamicas.Lista;
import tuberia.ClaveTuberia;
import tuberia.Tuberia;

public class EntradaDatosCiudad {
    public static void nueva(Scanner sc, Diccionario ciudades, DigrafoEtiq mapa){
        String nombre, nomenclatura;
        Double superficie, consumoPromedio;
        Ciudad ciudad;

        System.out.println("Nombre");
        nombre = sc.nextLine();

        if(!ciudades.existeClave(nombre.toLowerCase().strip())){
            System.out.println("Nomenclatura");
            nomenclatura = sc.nextLine();
    
            System.out.println("Superficie");
            superficie = EntradaNumerosValidados.decimalMayorA(sc, 0);
    
            System.out.println("Consumo promedio de metros cubicos por persona por dia");
            consumoPromedio = EntradaNumerosValidados.decimalMayorIgualA(sc, 0);

            ciudad = new Ciudad(nombre, nomenclatura, superficie, consumoPromedio);
            ciudades.insertar(nombre.toLowerCase().strip(), ciudad);
            mapa.insertarVertice(ciudad.getNomenclatura());

            System.out.println("Se agregó la ciudad");
            RegistroOperaciones.escribir("Se agregó la ciudad "+nombre);
        }else{
            System.out.println("La ciudad ya existe");
        }
    }

    public static Ciudad solicitarYObtenerCiudad(Scanner sc, Diccionario ciudades){
        String nombre;
        Ciudad ciudad;

        
        nombre = sc.nextLine().toLowerCase().strip();
        ciudad = (Ciudad) ciudades.obtenerDato(nombre);
            
        if(ciudad == null) System.out.println("La ciudad no existe");

        return ciudad;
    }

    public static void eliminar(Scanner sc, Diccionario ciudades, DigrafoEtiq mapa, HashMap<ClaveTuberia, Tuberia> mapeoATuberia){
        Ciudad ciudad;
        Object[] clavesMapeo;
        ClaveTuberia clave;

        ciudad = solicitarYObtenerCiudad(sc, ciudades);
            
        if(ciudad != null){
            ciudades.eliminar(ciudad.getNombre().toLowerCase().strip());
            mapa.eliminarVertice(ciudad.getNomenclatura());

            clavesMapeo = mapeoATuberia.keySet().toArray(); // Se crea un array de las claves del mapeo
            
            for (int i = 0; i < clavesMapeo.length; i++) {
                clave = (ClaveTuberia) clavesMapeo[i];
                
                // Se eliminan las tuberias que tengan relacion con la ciudad a eliminar
                if(clave.getNomOrigen().equals(ciudad.getNomenclatura()) || clave.getNomDestino().equals(ciudad.getNomenclatura())){
                    mapeoATuberia.remove(clave);
                }
            }

            RegistroOperaciones.escribir("Se eliminó la ciudad "+ciudad.getNombre());
            System.out.println("Se eliminó la ciudad");
        }
    }

    public static void modificar(Scanner sc, Diccionario ciudades){
        int eleccion;
        Double consumoPromedio;
        boolean modificar = true;
        Ciudad ciudad;

        ciudad = solicitarYObtenerCiudad(sc, ciudades);

        if(ciudad != null){
            while (modificar) {
                System.out.println("\nIngresar la opción del dato a modificar");
                System.out.println("1. Consumo promedio de metros cubicos por persona al dia");
                System.out.println("2. Cantidad de habitantes para un mes y año ya cargado");
                System.out.println("0. Salir");

                eleccion = sc.nextInt();
    
                switch (eleccion) {
                    case 1:
                        System.out.println("Ingresar el nuevo consumo promedio");
                        consumoPromedio = EntradaNumerosValidados.decimalMayorIgualA(sc, 0);
                        ciudad.setConsumoPromedio(consumoPromedio);
                        RegistroOperaciones.escribir("Se modificó el consumo promedio de la ciudad "+ciudad.getNombre());
                        System.out.println("Se modificó el consumo promedio");
                        modificar = false;
                        break;
                    case 2:
                        modificacionCantHabitantesEnAnioMes(sc, ciudad);
                        modificar = false;
                        break; 
                    case 0:
                        modificar = false;
                        break;   
                    default:
                        System.out.println("Opción inválida");
                        break;
                }
            }
        }
    }

    private static void modificacionCantHabitantesEnAnioMes(Scanner sc, Ciudad ciudad){
        int anio, mes, cantHabitantes;

        System.out.println("Año");
        anio = sc.nextInt();

        if(ciudad.existeAnio(anio)){
            mes = solicitarYObtenerMes(sc);
    
            System.out.println("Cantidad de habitantes");
            cantHabitantes = EntradaNumerosValidados.enteroMayorIgualA(sc, 0);
    
            ciudad.actualizarCantHabitantesEnAnioMes(cantHabitantes, anio, mes);
    
            RegistroOperaciones.escribir("Se modificó la cantidad de habitantes del año "+anio+" y mes "+mes+" de la ciudad "+ciudad.getNombre());
            System.out.println("Se modificó la cantidad de habitantes");
        }else{
            System.out.println("El año no esta cargado");
        }
    }

    public static void cargarCantHabitantesEnAnio(Scanner sc, Diccionario ciudades){
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        int anio, mes, cantHabitantes;
        Ciudad ciudad;
        int[] cantHabitantesPorMes;

        ciudad = solicitarYObtenerCiudad(sc, ciudades);

        if(ciudad != null){
            cantHabitantesPorMes = new int[12];

            System.out.println("Ingresar el año");
            anio = sc.nextInt();

            System.out.println("Ingresar la cantidad de habitantes para los meses");
            for (mes = 0; mes < meses.length; mes++) {
                System.out.println(meses[mes]);
                
                cantHabitantes = EntradaNumerosValidados.enteroMayorIgualA(sc, 0);
                cantHabitantesPorMes[mes] = cantHabitantes;
            }

            ciudad.registrarCantHabitantesEnAnio(anio, cantHabitantesPorMes);
            RegistroOperaciones.escribir("Se cargaron los habitantes por meses del año "+anio+" de la ciudad "+ciudad.getNombre());
            System.out.println("Se cargó el año");
        }
    }

    public static void consulta(Scanner sc, Diccionario ciudades){
        int eleccion;
        boolean seguir = true;
        
        while (seguir) {
            System.out.println("Ingresar la opción de su consulta");
            System.out.println("1. Mostrar la cantidad de habitantes y el volumen de agua que se habría distribuido en un año y mes determinado para una ciudad");
            System.out.println("2. Mostrar las ciudades cuyo nombre se encuentre en el rango de dos subcadenas minNomb y maxNomb (nombres de ciudades), y cuyo consumo de agua en un mes y año se encuentre en el rango de dos volúmenes de agua");
            System.out.println("3. Para un año dado, mostrar un listado de las ciudades ordenadas por consumo de agua anual de mayor a menor.");
            System.out.println("0. Salir");
            
            eleccion = sc.nextInt();
            sc.nextLine();

            switch (eleccion) {
                case 1:
                    consultaCantHabitantesYVolumenAgua(sc, ciudades);
                    seguir = false;
                    break;
                case 2:
                    consultaCiudadesEnRango(sc, ciudades);
                    seguir = false;
                    break;
                case 3:
                    consultaListadoCiudades(sc, ciudades);
                    seguir = false;
                case 0:
                    seguir = false;
                    break;
                default:
                    System.out.println("Opción inválida");
                    break;
            }
        }
        
    }

    private static void consultaCantHabitantesYVolumenAgua(Scanner sc, Diccionario ciudades){
        int anio, mes, cantHabitantes;
        double volumenAgua;
        Ciudad ciudad;

        ciudad = solicitarYObtenerCiudad(sc, ciudades);

        if(ciudad != null){
            System.out.println("Año");
            anio = sc.nextInt();
    
            if(ciudad.existeAnio(anio)){
                mes = solicitarYObtenerMes(sc);
                cantHabitantes = ciudad.obtenerCantHabitantesEnAnioMes(anio, mes);
                volumenAgua = ciudad.volumenDeAguaEnAnioMes(anio, mes);
    
                System.out.println("Cantidad de habitantes: "+cantHabitantes);
                System.out.println("Volumen de agua que se habría distribuido: "+ volumenAgua+" metros cúbicos");
                RegistroOperaciones.escribir("Se consultó sobre la cantidad de habitantes y volumen de agua del año "+anio+" y mes "+mes+" de la ciudad "+ciudad.getNombre());
            }else{
                System.out.println("El año no esta cargado");
            }
        }
    }

    private static void consultaCiudadesEnRango(Scanner sc, Diccionario ciudades) {
        String ciudad1, ciudad2;
        Lista listarCiu= new Lista();
        double vol1, vol2;
        int anio, mes;
        String ciudadesEnRango = "";

        System.out.println("Ingrese el nombre de la ciudad mínima");
        ciudad1 = sc.nextLine();

        System.out.println("Ingrese el nombre de la ciudad máxima");
        ciudad2 = sc.nextLine();

        System.out.println("Ingrese el año a examinar");
        anio = sc.nextInt();

        System.out.println("Ingrese el mes a determinar");
        mes = solicitarYObtenerMes(sc);

        System.out.println("Ingrese el volumen mínimo");
        vol1 = EntradaNumerosValidados.decimalMayorIgualA(sc, 0);

        System.out.println("Ingrese el volumen máximo");
        vol2 = EntradaNumerosValidados.decimalMayorIgualA(sc, vol1);

        listarCiu = ciudades.listarRangoDato(ciudad1, ciudad2);

        // De esta lista, elimino las ciudades que no cumplan con los requisitos y se agregan al listado las que si
        for (int i = listarCiu.longitud(); i > 0; i--) {
            Ciudad aux = (Ciudad) listarCiu.recuperar(i);

            if(aux.existeAnio(anio)){
                double consumoMensual = aux.volumenDeAguaEnAnioMes(anio, mes);
                
                if (consumoMensual <= vol1 || consumoMensual >= vol2) listarCiu.eliminar(i);
                else ciudadesEnRango += aux.getNombre()+"\n"; 
            }
        }
        
        if(ciudadesEnRango.isEmpty()) System.out.println("No hay ciudades que cumplan con las condiciones");
        else System.out.println(ciudadesEnRango);

        RegistroOperaciones.escribir("Se consultó por las ciudades cuyo nombre se encuentre enntre "+ciudad1+" y"+ciudad2+", y cuyo consumo de agua en un mes y año se encuentre entre "+vol1+" y "+vol2);
    }

    private static void consultaListadoCiudades(Scanner sc, Diccionario ciudades){
        int anio;
        String listado;
        
        System.out.println("Año");
        anio = sc.nextInt();

        listado = listadoCiudadesPorConsumo(ciudades, anio);

        if(listado.isEmpty()){
            System.out.println("No hay datos para el año "+anio);
        }else{
            System.out.println(listado);
        }

        RegistroOperaciones.escribir("Se consultó por un listado de las ciudades ordenadas por consumo de agua anual de mayor a menor para el año "+anio);
    }

    private static String listadoCiudadesPorConsumo(Diccionario ciudades, int anio){
        HeapMax heap = new HeapMax();
        //LISTO LAS CIUDADES DEL AVL     
        Lista list = ciudades.listarDatos();
        //LAS AGREGO AL HEAP QUE VERA DONDE COLOCARLA DEPENDIENDO SU CONSUMO
        double consumo;
        Ciudad verificada;
        VolumenCiudad volCiudad;

        while(!list.esVacia()){
            verificada = (Ciudad) list.recuperar(1);
            consumo= verificada.volumenDeAguaEnAnio(anio);
            
            if(consumo >= 0){
                volCiudad = new VolumenCiudad(verificada.getNombre(), consumo);
                heap.insertar(volCiudad);
            }
            
            list.eliminar(1);
        }

        String listado="";
        while(!heap.esVacio()){
            volCiudad = (VolumenCiudad) heap.recuperarCima();
            listado+= "Ciudad: "+volCiudad.getNombreCiudad() + ", consumo: "+String.format("%.2f", volCiudad.getVolumen())+"\n";
            heap.eliminarCima();
        }
        
        return listado;
    }

    private static int solicitarYObtenerMes(Scanner sc){
        int mes;

        System.out.println("Número del mes (1-12)");
        do {
            mes = sc.nextInt();
            sc.nextLine();
            if(mes < 1 || mes > 12) System.out.println("Ingresar un valor válido");
        } while (mes < 1 || mes > 12);

        return mes;
    }
}
