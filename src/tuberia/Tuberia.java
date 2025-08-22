package tuberia;

public class Tuberia {
    private double caudalMax; // en metros cubicos x hora
    private double caudalMin; // en metros cubicos x hora
    private double diametroTub; // Diametro de la tubera en milimetros
    private String estado; // activo/ en reparacion /en disenio /inactivo
    private ClaveTuberia clave; // ciudadPartida-ciudadLlegada

    public Tuberia(double caudalMax, double caudalMin, double diametroTub, String estado,
            String partidaTub, String llegadaTub) {
        this.caudalMax = caudalMax;
        this.caudalMin = caudalMin;
        this.diametroTub = diametroTub;
        this.estado = estado;
        //Una instancia de ClaveTuberia es creada y se le asocia la ciudad de partida y llegada de la tuberia
        this.clave = new ClaveTuberia(partidaTub, llegadaTub);
    }

    public double getCaudalMax() {
        return caudalMax;
    }

    public void setCaudalMax(double caudalMax) {
        this.caudalMax = caudalMax;
    }

    public double getCaudalMin() {
        return caudalMin;
    }

    public void setCaudalMin(double caudalMin) {
        this.caudalMin = caudalMin;
    }

    public double getDiametroTub() {
        return diametroTub;
    }

    public void setDiametroTub(double diametroTub) {
        this.diametroTub = diametroTub;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ClaveTuberia getNomenclatura() {
        return clave;
    }

    public void setNomenclatura(ClaveTuberia nomenclatura) {
        this.clave = nomenclatura;
    }

    @Override
    public String toString() {
        return this.estado;
    }
}