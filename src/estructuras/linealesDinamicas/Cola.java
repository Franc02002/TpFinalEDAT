package estructuras.linealesDinamicas;

public class Cola {
    private Nodo frente;
    private Nodo fin;

    public Cola(){
        this.frente = null;
        this.fin = null;
    }

    public boolean poner(Object elem){
        Nodo nuevoNodo = new Nodo(elem, null);
        
        if(this.esVacia()){
            frente = nuevoNodo;
            fin = nuevoNodo;
        }else{
            fin.setEnlace(nuevoNodo);

            fin = nuevoNodo;
        }

        return true;
    }

    public boolean sacar(){
        boolean exito = false;

        if(!this.esVacia()){
            frente = frente.getEnlace();
            
            if(frente == null) fin = null;

            exito = true;
        }

        return exito;
    }

    public Object obtenerFrente(){
        Object frenteElem = null;

        if(frente != null){
            frenteElem = this.frente.getElem(); 
        }

        return frenteElem;
    }

    public boolean esVacia(){
        return frente == null;
    }

    public void vaciar(){
        frente = null;
        fin = null;
    }

    public String toString(){
        String colaStr = "[";
        Nodo aux = frente;

        while (aux != null) {
            colaStr += aux.getElem().toString();
            
            if(aux.getEnlace() != null) colaStr += ",";

            aux = aux.getEnlace();
        }

        colaStr += "]";

        return colaStr;
    }

    public Cola clone(){
        Cola colaClone = new Cola();
        Nodo aux, nodoClone;
    
        if(!this.esVacia()){
            aux = frente;
            
            while (aux != null) {        
                nodoClone = new Nodo(aux.getElem(), null);

                if(colaClone.frente == null){ // Caso primer nodo en la cola
                    colaClone.frente = nodoClone;
                    colaClone.fin = nodoClone;
                }else{
                    colaClone.fin.setEnlace(nodoClone);

                    colaClone.fin = nodoClone;
                }

                aux = aux.getEnlace();
            }
        }

        return colaClone;
    }
}
