package ciudad;
import java.util.HashMap;

public class Ciudad {
    private String nombre;
    private String nomenclatura;
    private double superficie; 
    private double consumoPromedio; // m^3 por persona por dia
    private HashMap<Integer, int[]> cantHabitantes; 

    public Ciudad(String nombre, String nomenclatura, double superficie, double consumoPromedio){
        this.nombre = nombre;
        this.nomenclatura = nomenclatura;
        this.superficie = superficie;
        this.consumoPromedio = consumoPromedio;
        this.cantHabitantes = new HashMap<Integer, int[]>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getNomenclatura() {
        return nomenclatura;
    }

    public double getSuperficie() {
        return superficie;
    }

    public double getConsumoPromedio() {
        return consumoPromedio;
    }

    public void setConsumoPromedio(double consumoPromedio) {
        this.consumoPromedio = consumoPromedio;
    }

    public void registrarCantHabitantesEnAnio(int anio, int[] cantHabitantesPorMes){
        this.cantHabitantes.put(anio, cantHabitantesPorMes);
    }

    public boolean actualizarCantHabitantesEnAnioMes(int cantHabitantes, int anio, int mes){
        boolean exito = false;
        int posMes = mes-1;
        int[] mesesAnio = this.cantHabitantes.get(anio); 
        
        if(mesesAnio != null){
            mesesAnio[posMes] = cantHabitantes;
            exito = true;
        }
        
        return exito;
    }

    public int obtenerCantHabitantesEnAnioMes(int anio, int mes){
        int cantHabitantes = -1;
        int posMes = mes-1;
        int[] mesesAnio = this.cantHabitantes.get(anio); 

        if(mesesAnio != null) cantHabitantes = mesesAnio[posMes];

        return cantHabitantes;
    }

    public double volumenDeAguaEnAnioMes(int anio, int mes){
        double volumen = -1;
        int cantHabitantes = this.obtenerCantHabitantesEnAnioMes(anio, mes);

        if(cantHabitantes != -1) volumen = cantHabitantes*this.consumoPromedio*30;

        return volumen;
    }

    public double volumenDeAguaEnAnio(int anio){
        double volumen=-1;
        int[] mesesAnio = this.cantHabitantes.get(anio); 

        if(mesesAnio != null){
            volumen = 0;

            for (int i = 0; i < mesesAnio.length; i++) {
                volumen += mesesAnio[i]*this.consumoPromedio*30;
            }
        }
        
        return volumen;
    }

    public boolean existeAnio(int anio){
        return this.cantHabitantes.containsKey(anio);
    }

    public String toString(){
        return this.nombre;
    }
}
