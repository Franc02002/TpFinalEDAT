package estructuras.digrafoEtiquetado;

public class NodoAdy {
    private NodoVert vertice;
    private NodoAdy sigAdyacente;
    private double etiqueta;

    public NodoAdy(NodoVert vertice, NodoAdy sigAdyacente){
        this.vertice = vertice;
        this.sigAdyacente = sigAdyacente;
    }

    public NodoAdy(NodoVert vertice, NodoAdy sigAdyacente, double etiqueta){
        this.vertice = vertice;
        this.sigAdyacente = sigAdyacente;
        this.etiqueta = etiqueta;
    }

    public NodoVert getVertice(){
        return this.vertice;
    }

    public NodoAdy getSigAdyacente(){
        return this.sigAdyacente;
    }

    public void setVertice(NodoVert vertice){
        this.vertice = vertice;
    }

    public void setSigAdyacente(NodoAdy sigAdyacente){
        this.sigAdyacente = sigAdyacente;
    }

    public double getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(double etiqueta) {
        this.etiqueta = etiqueta;
    }
}
