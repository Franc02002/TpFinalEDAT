package estructuras.diccionario;

import estructuras.linealesDinamicas.Lista;

public class Diccionario {
    private NodoAVLDicc raiz;

    public Diccionario(){
        this.raiz = null;
    }

    public boolean insertar(Comparable clave, Object dato){
        boolean exito;

        if(this.esVacio()){
            this.raiz = new NodoAVLDicc(clave, dato, null, null);
            exito = true;
        }else{
            exito = insertarAux(this.raiz, null, clave, dato);
        }

        return exito;
    }

    private boolean insertarAux(NodoAVLDicc nodo, NodoAVLDicc padre, Comparable clave, Object dato){ // pre-condicion: el arbol no es vacio
        boolean exito = false;
        int comparacion;

        comparacion = nodo.getClave().compareTo(clave);

        if(comparacion > 0){
            if(nodo.getIzquierdo() == null){
                nodo.setIzquierdo(new NodoAVLDicc(clave, dato, null, null));
                exito = true;
            }else{
                exito = insertarAux(nodo.getIzquierdo(), nodo, clave, dato);
            }
        }else if(comparacion < 0){
            if(nodo.getDerecho() == null){
                nodo.setDerecho(new NodoAVLDicc(clave, dato, null, null));
                exito = true;
            }else{
                exito = insertarAux(nodo.getDerecho(), nodo, clave, dato);
            }
        }

        if(exito) verificarBalance(nodo, padre);

        return exito;
    }

    private void verificarBalance(NodoAVLDicc nodo, NodoAVLDicc padre){
        int balance = calcularBalance(nodo.getIzquierdo(), nodo.getDerecho());

        if(balance == 2 || balance == -2){
            balancear(nodo, padre, balance);
        }else{
            // Si el subarbol con raiz nodo no esta desbalanceado, recalculamos su altura por posibles balanceos anteriores o, por un nuevo elem que se inserto o elimino
            nodo.recalcularAltura();
        }
    }

    private void balancear(NodoAVLDicc nodo, NodoAVLDicc padre, int balance){
        NodoAVLDicc nodoHijo, raizNueva;
        int balanceHijo;

        if(balance == 2) { // Esta caido hacia la izquierda
            nodoHijo = nodo.getIzquierdo();
            balanceHijo = calcularBalance(nodoHijo.getIzquierdo(), nodoHijo.getDerecho());

            // si esta el hijo esta caido hacia la derecha, rotacion doble izquierda-derecha
            if(balanceHijo == -1) nodo.setIzquierdo(rotarIzquierda(nodoHijo));

            raizNueva = rotarDerecha(nodo);
        }else{ // Esta caido hacia la derecha
            nodoHijo = nodo.getDerecho();
            balanceHijo = calcularBalance(nodoHijo.getIzquierdo(), nodoHijo.getDerecho());

            // si el hijo esta caido hacia la izquierda, rotacion doble derecha-izquierda
            if(balanceHijo == 1) nodo.setDerecho(rotarDerecha(nodoHijo));

            raizNueva = rotarIzquierda(nodo);
        }

        // Se asigna como hijo de padre, de acuerdo al caso, la raiz nueva que quedo como resultado de la rotacion 
        if (padre == null) this.raiz = raizNueva;
        else if(padre.getClave().compareTo(nodo.getClave()) > 0) padre.setIzquierdo(raizNueva);
        else padre.setDerecho(raizNueva);
    }

    private NodoAVLDicc rotarIzquierda(NodoAVLDicc raiz){
        NodoAVLDicc raizNueva = raiz.getDerecho();
        NodoAVLDicc temp = raizNueva.getIzquierdo();
        raizNueva.setIzquierdo(raiz);
        raiz.setDerecho(temp);

        // actualizar las alturas
        raiz.recalcularAltura();
        raizNueva.recalcularAltura();

        return raizNueva;
    }

    private NodoAVLDicc rotarDerecha(NodoAVLDicc raiz){
        NodoAVLDicc raizNueva = raiz.getIzquierdo();
        NodoAVLDicc temp = raizNueva.getDerecho();
        raizNueva.setDerecho(raiz);
        raiz.setIzquierdo(temp);

        // actualizar alturas de nodos
        raiz.recalcularAltura();
        raizNueva.recalcularAltura();

        return raizNueva;
    }

    private int calcularBalance(NodoAVLDicc izq, NodoAVLDicc der){
        int alturaIzq = -1, alturaDer = -1;
        
        if(izq != null) alturaIzq = izq.getAltura();

        if(der != null) alturaDer = der.getAltura();

        return alturaIzq - alturaDer;
    }

    public boolean eliminar(Comparable clave){
        boolean exito = eliminarAux(this.raiz, null, clave);

        return exito;
    }

    private boolean eliminarAux(NodoAVLDicc nodo, NodoAVLDicc padre, Comparable clave){
        boolean exito = false;
        int comparacion;
        NodoAVLDicc candidato;

        if(nodo != null){
            comparacion = nodo.getClave().compareTo(clave);

            if(comparacion == 0){
                if(nodo.getIzquierdo() == null && nodo.getDerecho() == null){
                    eliminarNodoHoja(nodo, padre);
                }else if(nodo.getIzquierdo() != null && nodo.getDerecho() != null){
                    // caso de nodo con ambos hijos, se reemplaza la clave y dato del nodo por la del candidato
                    candidato = obtenerCandidato(nodo.getIzquierdo(), nodo);
                    
                    nodo.setClave(candidato.getClave());
                    nodo.setDato(candidato.getDato());

                    verificarBalance(nodo, padre); // Como el nodo no se elimina, se verifica el balance
                }else{
                    eliminarNodoConUnicoHijo(nodo, padre);
                }
                
                exito = true;
            }else{
                if(comparacion > 0) exito = eliminarAux(nodo.getIzquierdo(), nodo, clave);
                else exito = eliminarAux(nodo.getDerecho(), nodo, clave);

                if(exito) verificarBalance(nodo, padre);
            } 
        }

        return exito;
    }

    private void eliminarNodoHoja(NodoAVLDicc nodo, NodoAVLDicc padre){
        if(padre == null){
            this.raiz = null;
        }else{
            if(padre.getClave().compareTo(nodo.getClave()) > 0) padre.setIzquierdo(null);
            else padre.setDerecho(null);
        }
    }

    private void eliminarNodoConUnicoHijo(NodoAVLDicc nodo, NodoAVLDicc padre){
        NodoAVLDicc hijoDeNodo;

        if(nodo.getIzquierdo() != null) hijoDeNodo = nodo.getIzquierdo();
        else hijoDeNodo = nodo.getDerecho();

        if(padre == null){
            this.raiz = hijoDeNodo;
        }else{
            if(padre.getClave().compareTo(nodo.getClave()) > 0) padre.setIzquierdo(hijoDeNodo);
            else padre.setDerecho(hijoDeNodo);
        }
    }

    private NodoAVLDicc obtenerCandidato(NodoAVLDicc nodo, NodoAVLDicc padre){ // Se obtiene el elem con mayor clave del subarbol izquierdo de nodo
        NodoAVLDicc candidato;

        if(nodo.getDerecho() != null){
            candidato = obtenerCandidato(nodo.getDerecho(), nodo);

            verificarBalance(nodo, padre);
        }else{
            candidato = nodo;

            // Si se encontro el candidato se verifican los casos para su eliminacion
            if(nodo.getIzquierdo() == null) eliminarNodoHoja(nodo, padre);
            else eliminarNodoConUnicoHijo(nodo, padre);
        }

        return candidato;
    }

    public Object obtenerDato(Comparable clave){
        Object dato = obtenerDatoAux(this.raiz, clave);

        return dato;
    }

    private Object obtenerDatoAux(NodoAVLDicc nodo, Comparable clave){
        Object dato = null;
        int comparacion;

        if(nodo != null){
            comparacion = nodo.getClave().compareTo(clave);

            if(comparacion == 0){
                dato = nodo.getDato();
            }else if(comparacion > 0){
                dato = obtenerDatoAux(nodo.getIzquierdo(), clave);
            }else{
                dato = obtenerDatoAux(nodo.getDerecho(), clave);
            }
        }

        return dato;
    }

    public boolean existeClave(Comparable clave){
        boolean existe = existeClaveAux(this.raiz, clave);

        return existe;
    }

    private boolean existeClaveAux(NodoAVLDicc nodo, Comparable clave){
        boolean existe = false;
        int comparacion;

        if(nodo != null) {
            comparacion = nodo.getClave().compareTo(clave);

            if(comparacion == 0){
                existe = true;
            }else if(comparacion > 0){
                existe = existeClaveAux(nodo.getIzquierdo(), clave);
            }else{
                existe = existeClaveAux(nodo.getDerecho(), clave);
            }
        }

        return existe;
    }

    public Lista listarClaves(){
        Lista ls = new Lista();
        listarClavesAux(this.raiz, ls);
        return ls;
    }

    private void listarClavesAux(NodoAVLDicc nodo, Lista ls){
        if(nodo != null){
            listarClavesAux(nodo.getIzquierdo(), ls);
            ls.insertar(nodo.getClave(), ls.longitud()+1);
            listarClavesAux(nodo.getDerecho(), ls);
        }
    }

    public Lista listarDatos(){
        Lista ls = new Lista();
        listarDatosAux(this.raiz, ls);
        return ls;
    }

    private void listarDatosAux(NodoAVLDicc nodo, Lista ls){
        if(nodo != null){
            listarDatosAux(nodo.getIzquierdo(), ls);
            ls.insertar(nodo.getDato(), ls.longitud()+1);
            listarDatosAux(nodo.getDerecho(), ls);
        }
    }

    public Lista listarRangoDato(Comparable claveMinimo, Comparable claveMaximo){
        Lista listaRango = new Lista();
        Comparable temp;

        if(claveMinimo.compareTo(claveMaximo) > 0){
            temp = claveMinimo;
            claveMinimo = claveMaximo;
            claveMaximo = temp;
        }

        listarRangoDatoAux(this.raiz, listaRango, claveMinimo, claveMaximo);
        return listaRango;
    }

    private void listarRangoDatoAux(NodoAVLDicc nodo, Lista ls, Comparable min, Comparable max){
        int comparacionMin, comparacionMax;

        if(nodo != null){
            comparacionMin = nodo.getClave().compareTo(min);
            comparacionMax = nodo.getClave().compareTo(max);
            
            if(comparacionMin > 0) listarRangoDatoAux(nodo.getIzquierdo(), ls, min, max);

            if(comparacionMin >= 0 && comparacionMax <= 0) ls.insertar(nodo.getDato(), ls.longitud()+1);
                
            if(comparacionMax < 0) listarRangoDatoAux(nodo.getDerecho(), ls, min, max);
        }
    }

    public Diccionario clone(){
        Diccionario clone = new Diccionario();
        clone.raiz = cloneAux(this.raiz);
        return clone;
    }

    private NodoAVLDicc cloneAux(NodoAVLDicc nodo){
        NodoAVLDicc nodoClone;

        if(nodo != null){
            nodoClone = new NodoAVLDicc(nodo.getClave(), nodo.getDato(), null, null);

            nodoClone.setIzquierdo(cloneAux(nodo.getIzquierdo()));
            nodoClone.setDerecho(cloneAux(nodo.getDerecho()));
            nodoClone.recalcularAltura();
        }else{
            nodoClone = null;
        }

        return nodoClone;
    }

    public boolean esVacio(){
        return this.raiz == null;
    }

    public String toString(){
        String strArbBB = toStringAux(this.raiz);

        return strArbBB;
    }

    private String toStringAux(NodoAVLDicc n){
        String str = "";

        if(n != null){
            str += n.getClave().toString() + " (alt: "+n.getAltura()+") ->";

            str += " HI: ";
            if(n.getIzquierdo() != null) str += n.getIzquierdo().getClave().toString();
            else str += "-";

            str += " HD: ";
            if(n.getDerecho() != null) str += n.getDerecho().getClave().toString();
            else str += "-";

            str += "\n";

            str += toStringAux(n.getIzquierdo());
            str += toStringAux(n.getDerecho());
        }

        return str;
    }
}
