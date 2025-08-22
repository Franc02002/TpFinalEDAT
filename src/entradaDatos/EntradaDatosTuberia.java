package entradaDatos;

import java.util.HashMap;
import java.util.Scanner;
import ciudad.Ciudad;
import controladoresArchivos.RegistroOperaciones;
import estructuras.diccionario.Diccionario;
import estructuras.digrafoEtiquetado.DigrafoEtiq;
import tuberia.ClaveTuberia;
import tuberia.Tuberia;

public class EntradaDatosTuberia {
    private static final String[] estados = { "Activo", "Inactivo", "En reparación", "En diseño" };

    public static void nueva(Scanner sc, DigrafoEtiq mapa, HashMap mapeoATuberia, Diccionario ciudades) {
        Ciudad origen, destino;
        boolean seguir = false;
        do {
            System.out.println("Ingresar la ciudad origen");
            origen = EntradaDatosCiudad.solicitarYObtenerCiudad(sc, ciudades);
            System.out.println("Ingresar la ciudad destino");
            destino = EntradaDatosCiudad.solicitarYObtenerCiudad(sc, ciudades);
            if (origen != null & destino != null) {
                seguir = true;
            } else {
                System.out.println("ERROR AL ENCONTRAR LAS CIUDADES, VUELVA A INGRESAR LOS DATOS");
            }
        } while (!seguir);

        // Si las ciudades existen, busco si existe una tuberia que conecte ambas
        ClaveTuberia c1 = new ClaveTuberia(origen.getNomenclatura(), destino.getNomenclatura());
        boolean existeTub = mapeoATuberia.containsKey(c1);
        // Si no existe la tuberia en el hash, pido info completa de la tub y agrego la
        // tuberia al
        // HashMap y al Grafo
        if (!existeTub) {
            System.out.println("Ingrese el caudal minimo");
            double caumin = EntradaNumerosValidados.decimalMayorIgualA(sc, 0);
            System.out.println("Ingrese el caudal maximo");
            double cauMax = EntradaNumerosValidados.decimalMayorIgualA(sc, caumin);
            System.out.println("Ingrese el diametro de la tuberia");
            double diam = EntradaNumerosValidados.decimalMayorA(sc, 0);

            String estado = solicitarYObtenerEstado(sc);

            Tuberia nuevaTub = new Tuberia(cauMax, caumin, diam, estado, origen.getNomenclatura(),
                    destino.getNomenclatura());

            mapeoATuberia.put(c1, nuevaTub);
            // Suponiendo que debido a que encontramos ambas ciudades en el AVL y en el hash
            // no existe la tuberia, luego de agregarla en el HASH tambien la agregaremos al
            // DIGRAFO
            mapa.insertarArco(origen.getNomenclatura(), destino.getNomenclatura(), nuevaTub.getCaudalMax());

            System.out.println("Se agregó la tuberia");
            RegistroOperaciones.escribir("Se agregó la tuberia " + nuevaTub.getNomenclatura());
        } else {
            System.out.println("La tuberia ya existe");
        }

    }

    public static void eliminar(Scanner sc, DigrafoEtiq mapa, HashMap mapeoATuberia, Diccionario ciudades) {
        Ciudad origen, destino;

        boolean seguir = false;
        do {
            System.out.println("Ingresar la ciudad origen");
            origen = EntradaDatosCiudad.solicitarYObtenerCiudad(sc, ciudades);
            System.out.println("Ingresar la ciudad destino");
            destino = EntradaDatosCiudad.solicitarYObtenerCiudad(sc, ciudades);
            if (origen != null & destino != null) {
                seguir = true;
            } else {
                System.out.println("ERROR AL ENCONTRAR LAS CIUDADES, VUELVA A INGRESAR LOS DATOS");
            }
        } while (!seguir);

        // Si las cuidades existen, busco si existe una tuberia que conecte ambas
        if (seguir) {
            // C1 ES LA KEY DE POSIBLE TUBERIA EXISTENTE
            ClaveTuberia c1 = new ClaveTuberia(origen.getNomenclatura(), destino.getNomenclatura());
            boolean existeTub = mapeoATuberia.containsKey(c1);
            // Si la tuberia existe procedo a eliminarla, caso contrario el metodo devolvera
            // false
            if (existeTub) {
                Tuberia tub = (Tuberia) mapeoATuberia.get(c1);
                mapeoATuberia.remove(c1);
                mapa.eliminarArco(origen.getNomenclatura(), destino.getNomenclatura(), tub.getCaudalMax());

                System.out.println("Se eliminó la tuberia");
                RegistroOperaciones.escribir("Se eliminó la tuberia " + tub.getNomenclatura());
            } else {
                System.out.println("La tuberia no existe");
            }
        }
    }

    public static void modificar(Scanner sc, HashMap mapeo, Diccionario ciudades, DigrafoEtiq mapa) {
        Ciudad origen, destino;
        String msgModificacion = null;

         boolean seguir = false;
        do {
            System.out.println("Ingresar la ciudad origen");
            origen = EntradaDatosCiudad.solicitarYObtenerCiudad(sc, ciudades);
            System.out.println("Ingresar la ciudad destino");
            destino = EntradaDatosCiudad.solicitarYObtenerCiudad(sc, ciudades);
            if (origen != null & destino != null) {
                seguir = true;
            }else{
                System.out.println("ERROR AL ENCONTRAR LAS CIUDADES, VUELVA A INGRESAR LOS DATOS");
            }
        } while (!seguir);
                // C1 ES LA KEY DE POSIBLE TUBERIA EXISTENTE
                ClaveTuberia c1 = new ClaveTuberia(origen.getNomenclatura(), destino.getNomenclatura());
                boolean existeTub = mapeo.containsKey(c1);
                boolean seguir2 = true;

                // Si la tuberia existe procedo a solicitar el dato a cambiar
                if (existeTub) {
                    Tuberia tub = (Tuberia) mapeo.get(c1);

                    while (seguir2) {
                        System.out.println("Indique que desea modificar de la tuberia");
                        System.out.println("1. Cambiar caudal mínimo");
                        System.out.println("2. Cambiar caudal máximo");
                        System.out.println("3. Cambiar el diametro");
                        System.out.println("4. Cambiar el estado");
                        System.out.println("0. Salir");
                        int respuesta = sc.nextInt();

                        switch (respuesta) {
                            case 1:
                                System.out.println("Indique el nuevo caudal mínimo de la tuberia");
                                double nuevoCMin = EntradaNumerosValidados.decimalMayorIgualA(sc, 0);
                                tub.setCaudalMin(nuevoCMin);
                                seguir2 = false;
                                msgModificacion = "el caudal mínimo";
                                break;
                            case 2:
                                System.out.println("Indique el nuevo caudal máximo de la tuberia");
                                double nuevoCMax = EntradaNumerosValidados.decimalMayorIgualA(sc, tub.getCaudalMin());
                                tub.setCaudalMax(nuevoCMax);
                                mapa.modificarEtiquetaArco(tub.getNomenclatura().getNomOrigen(),
                                        tub.getNomenclatura().getNomDestino(), nuevoCMax);
                                msgModificacion = "el caudal máximo";
                                seguir2 = false;
                                break;

                            case 3:
                                System.out.println("Indique el nuevo diametro de la tuberia");
                                double nuevDiam = EntradaNumerosValidados.decimalMayorA(sc, 0);
                                tub.setDiametroTub(nuevDiam);
                                seguir2 = false;
                                msgModificacion = "el diametro";
                                break;
                            case 4:
                                String estado = solicitarYObtenerEstado(sc);
                                tub.setEstado(estado);
                                seguir2 = false;
                                msgModificacion = "el estado";
                                break;
                            case 0:
                                seguir2 = false;
                                break;
                            default:
                                System.out.println("Opción inválida");
                                break;
                        }

                        if (msgModificacion != null) {
                            System.out.println("Se modificó la tuberia");
                            RegistroOperaciones.escribir(
                                    "Se modificó " + msgModificacion + " de la tuberia " + tub.getNomenclatura());
                        }
                    }
                } else {
                    System.out.println("La tuberia no existe");
                }
            }
        
    

    private static String solicitarYObtenerEstado(Scanner sc) {
        int eleccionNuevoEst;

        System.out.println("Indique el nuevo estado de la tuberia");

        for (int i = 0; i < estados.length; i++) { // Escribir estados
            System.out.println((i + 1) + ". " + estados[i]);
        }

        do {
            eleccionNuevoEst = sc.nextInt();

            if (eleccionNuevoEst < 1 || eleccionNuevoEst > estados.length)
                System.out.println("Opción inválida");
        } while (eleccionNuevoEst < 1 || eleccionNuevoEst > estados.length);

        return estados[eleccionNuevoEst - 1]; // Se resta 1 ya que las opciones se enumeran desde 1
    }
}
