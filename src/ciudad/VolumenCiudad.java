package ciudad;

public class VolumenCiudad implements Comparable {
    private String ciudad;
    private Double volumen;

    public VolumenCiudad(String c, Double v) {
        this.ciudad = c;
        this.volumen = v;
    }

    public String getNombreCiudad(){
        return this.ciudad;
    }

    public Double getVolumen() {
        return volumen;
    }

    @Override
    public int compareTo(Object aux) {
        VolumenCiudad aux1 = (VolumenCiudad) aux;
        int i = this.volumen.compareTo(aux1.volumen);

        return i;
    }
}
