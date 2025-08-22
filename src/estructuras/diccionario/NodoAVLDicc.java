package estructuras.diccionario;

public class NodoAVLDicc {
    private Comparable clave;
    private Object dato;
    private NodoAVLDicc izquierdo;
    private NodoAVLDicc derecho;
    private int altura;

    public NodoAVLDicc(Comparable clave, Object dato, NodoAVLDicc izquierdo, NodoAVLDicc derecho){
        this.clave = clave;
        this.dato = dato;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
        this.altura = 0;
    }

    public Comparable getClave(){
        return this.clave;
    }

    public Object getDato() {
        return dato;
    }

    public NodoAVLDicc getIzquierdo(){
        return this.izquierdo;
    }

    public NodoAVLDicc getDerecho() {
        return this.derecho;
    }

    public int getAltura(){
        return this.altura;
    }

    public void setClave(Comparable clave) {
        this.clave = clave;
    }

    public void setDato(Object dato) {
        this.dato = dato;
    }

    public void setIzquierdo(NodoAVLDicc izquierdo) {
        this.izquierdo = izquierdo;
    }

    public void setDerecho(NodoAVLDicc derecho){
        this.derecho = derecho;
    }

    public void recalcularAltura() {
        int alturaIzq = -1, alturaDer = -1;

        if(izquierdo != null) alturaIzq = izquierdo.getAltura();

        if(derecho != null) alturaDer = derecho.getAltura();

        if(alturaIzq > alturaDer) this.altura = alturaIzq+1;
        else this.altura = alturaDer+1;
    }
}
