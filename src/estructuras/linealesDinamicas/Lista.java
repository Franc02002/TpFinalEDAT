package estructuras.linealesDinamicas;

public class Lista {
    private Nodo cabecera;
    private int longitud;

    public Lista(){
        cabecera = null;
        longitud = 0;
    }

    public boolean insertar(Object elem, int pos){
        boolean exito = false;  
        Nodo nuevoNodo, aux;
        int cont;

        if(pos >= 1 && pos <= this.longitud+1){
            if(pos == 1){
                cabecera = new Nodo(elem, this.cabecera);
            }else{
                cont = 1;
                aux = cabecera;

                // obtener el nodo anterior a la posicion
                while (cont < pos-1) {
                    aux = aux.getEnlace();
                    cont++;
                }

                nuevoNodo = new Nodo(elem, aux.getEnlace());
                aux.setEnlace(nuevoNodo);
            }

            longitud++;
            exito = true;
        }

        return exito;
    }

    public boolean eliminar(int pos){
        boolean exito = false;
        int cont;
        Nodo aux, nodoAEliminar;

        if(pos >= 1 && pos <= longitud){
            if(pos == 1) {
                cabecera = cabecera.getEnlace();
            }else{
                cont = 1;
                aux = cabecera;

                // obtener el nodo anterior a la posicion
                while (cont < pos-1) {
                    aux = aux.getEnlace();
                    cont++;
                }

                nodoAEliminar = aux.getEnlace(); 

                aux.setEnlace(nodoAEliminar.getEnlace());
            }

            longitud--;
            exito = true;
        }

        return exito;
    }

    public Object recuperar(int pos){
        Object elemRecuperado = null;
        int cont;
        Nodo aux;

        if(pos >= 1 && pos <= this.longitud){
            cont = 1;
            aux = cabecera;

            while (cont < pos) {
                aux = aux.getEnlace();
                cont++;
            }

            elemRecuperado = aux.getElem();
        }

        return elemRecuperado;
    }

    public int localizar(Object elem){
        int pos = -1;
        Nodo aux = cabecera;
        int cont = 1;

        while (pos == -1 && cont <= longitud) {
            if(aux.getElem().equals(elem)){
                pos = cont;
            }else{
                aux = aux.getEnlace();
                cont++;
            }
        }

        return pos;
    }

    public void vaciar(){
        this.cabecera = null;
        longitud = 0;
    }

    public boolean esVacia(){
        return this.cabecera == null;
    }

    public int longitud(){
        return longitud;
    }

    public Lista clone(){
        Lista listaClone = new Lista();
        Nodo aux, actual, siguiente;

        if(!this.esVacia()){
            listaClone.cabecera = new Nodo(cabecera.getElem(), null);

            actual = listaClone.cabecera;
            aux = cabecera;

            while (aux.getEnlace() != null) {
                aux = aux.getEnlace();
                siguiente = new Nodo(aux.getElem(), null);

                actual.setEnlace(siguiente);

                actual = siguiente;
            }

            listaClone.longitud = this.longitud;
        }

        return listaClone;
    }

    public String toString() {
        String listaStr = "[";
        Nodo aux = cabecera;

        while (aux != null) {
            listaStr += aux.getElem().toString();

            if(aux.getEnlace() != null) listaStr += ",";

            aux = aux.getEnlace();
        }

        listaStr += "]";

        return listaStr;
    }
}
