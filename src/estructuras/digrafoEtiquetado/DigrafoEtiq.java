package estructuras.digrafoEtiquetado;

import java.util.HashMap;
import estructuras.linealesDinamicas.Cola;
import estructuras.linealesDinamicas.Lista;

public class DigrafoEtiq{
    private NodoVert inicio;
    
    public DigrafoEtiq(){
        this.inicio = null;
    }

    public boolean insertarVertice(Object elem){
        boolean exito = false;
        NodoVert aux = buscarVertice(elem);

        if(aux == null){
            this.inicio = new NodoVert(elem, this.inicio);
            exito = true;
        }

        return exito;
    }

    private NodoVert buscarVertice(Object elem){
        NodoVert vertice = this.inicio;
        
        while (vertice != null && !vertice.getElem().equals(elem)) {
           vertice = vertice.getSigVertice(); 
        }  

        return vertice;
    }

    public boolean eliminarVertice(Object elem){
        boolean exito = false;
        NodoVert auxAnterior = null;
        NodoVert aux = this.inicio;

        while (aux != null && !exito) {
            if (aux.getElem().equals(elem)) {
                if(auxAnterior == null){
                    this.inicio = aux.getSigVertice();
                }else{
                    auxAnterior.setSigVertice(aux.getSigVertice());
                }

                eliminarArcosHacia(aux);
                exito = true;
            }else{
                auxAnterior = aux;
                aux = aux.getSigVertice();
            }
        }

        return exito;
    }

    private void eliminarArcosHacia(NodoVert vertAEliminar){
        boolean seElimino;
        NodoVert vertice = this.inicio; 
        NodoAdy auxAdy, auxAdyAnterior;

        while (vertice != null) {
            auxAdyAnterior = null;
            auxAdy = vertice.getPrimerAdy();
            seElimino = false;

            while (auxAdy != null && !seElimino) {
                if(auxAdy.getVertice().getElem().equals(vertAEliminar.getElem())){ // Si se encuentra un arco hacia el vertice a eliminar
                    if(auxAdyAnterior == null){
                        vertice.setPrimerAdy(auxAdy.getSigAdyacente());
                    }else{
                        auxAdyAnterior.setSigAdyacente(auxAdy.getSigAdyacente());
                    }

                    seElimino = true;
                }else{
                    auxAdyAnterior = auxAdy;
                    auxAdy = auxAdy.getSigAdyacente();
                }
            }

            vertice = vertice.getSigVertice();
        }
    }

    public boolean insertarArco(Object origen, Object destino, double etiqueta){
        NodoVert vertOrigen = null;
        NodoVert vertDestino = null;
        NodoVert aux = this.inicio;
        boolean exito = false;

        while ((vertOrigen == null || vertDestino == null) && aux != null) {
            if(aux.getElem().equals(origen)) vertOrigen = aux;
            else if(aux.getElem().equals(destino)) vertDestino = aux;

            aux = aux.getSigVertice();
        }

        if(vertOrigen != null && vertDestino != null){
            vertOrigen.setPrimerAdy(new NodoAdy(vertDestino, vertOrigen.getPrimerAdy(), etiqueta));

            exito = true;
        }

        return exito;
    }

    public boolean eliminarArco(Object origen, Object destino, double etiqueta){
        boolean exito = false;
        NodoVert vertOrigen = null;
        NodoVert vertDestino = null;
        NodoVert aux = this.inicio;
        
        while ((vertOrigen == null || vertDestino == null) && aux != null) {
            if(aux.getElem().equals(origen)) vertOrigen = aux;
            else if(aux.getElem().equals(destino)) vertDestino = aux;

            aux = aux.getSigVertice();
        }

        if(vertOrigen != null && vertDestino != null){
            exito = eliminarAdyacente(vertOrigen, vertDestino, etiqueta);
        }

        return exito;
    }

    public boolean modificarEtiquetaArco(Object origen, Object destino, double etiqueta){
        NodoVert vertOrigen = buscarVertice(origen);
        NodoAdy ady;
        boolean exito = false;

        if(vertOrigen != null){
            ady = vertOrigen.getPrimerAdy();

            while (ady != null && !exito) {
                if(ady.getVertice().getElem().equals(destino)){
                    ady.setEtiqueta(etiqueta);
                    exito = true;
                }
    
                ady = ady.getSigAdyacente();
            }
        }

        return exito;
    }   

    private boolean eliminarAdyacente(NodoVert vertice, NodoVert vertAEliminar, double etiqueta){
        NodoAdy anteriorAdy = null;
        NodoAdy actualAdy = vertice.getPrimerAdy();
        boolean exito = false;

        while (actualAdy != null && !exito) {
            if(actualAdy.getVertice().equals(vertAEliminar) && actualAdy.getEtiqueta() == etiqueta){
                if(anteriorAdy == null){
                    vertice.setPrimerAdy(actualAdy.getSigAdyacente());
                }else{
                    anteriorAdy.setSigAdyacente(actualAdy.getSigAdyacente());
                }

                exito = true;
            }else{
                anteriorAdy = actualAdy;
                actualAdy = actualAdy.getSigAdyacente();
            }
        }

        return exito;
    }

    public boolean existeVertice(Object elem){
        boolean existe = false;
        NodoVert vertice = buscarVertice(elem);

        if (vertice != null) existe = true;
            
        return existe;
    }

    public boolean existeArco(Object origen, Object destino){
        boolean existe = false;
        NodoVert vertOrigen = null, vertDestino = null;
        NodoVert auxVert = this.inicio;
        NodoAdy auxAdy;

        // Se buscan los nodos origen y destino
        while ((vertOrigen == null || vertDestino == null) && auxVert != null) {
            if(auxVert.getElem().equals(origen)) vertOrigen = auxVert;
            else if(auxVert.getElem().equals(destino)) vertDestino = auxVert;

            auxVert = auxVert.getSigVertice();
        }

        // Si existen los nodos, se busca si existe un arco de origen a destino
        if(vertOrigen != null && vertDestino != null){
            auxAdy = vertOrigen.getPrimerAdy();

            while(auxAdy != null && !existe) {
                if(auxAdy.getVertice().getElem().equals(destino)) {
                    existe = true;
                }else{
                    auxAdy = auxAdy.getSigAdyacente();
                }
            }
        }

        return existe;
    }

    public boolean existeCamino(Object origen, Object destino){
        boolean existe = false;
        NodoVert vertOrigen = null;
        NodoVert vertDestino = null;
        NodoVert aux = this.inicio;
        Lista visitados;

        while (aux != null && (vertOrigen == null || vertDestino == null)) {
            if(aux.getElem().equals(origen)) vertOrigen = aux;
            else if(aux.getElem().equals(destino)) vertDestino = aux;

            aux = aux.getSigVertice();
        }

        if(vertOrigen != null && vertDestino != null){
            visitados = new Lista();
            existe = existeCaminoAux(vertOrigen, destino, visitados);
        }

        return existe;
    }

    private boolean existeCaminoAux(NodoVert nodo, Object destino, Lista visitados){
        boolean existe = false;
        NodoAdy ady;

        if(!nodo.getElem().equals(destino)){  
            visitados.insertar(nodo.getElem(), 1);
            ady = nodo.getPrimerAdy();

            while (ady != null && !existe) {
                if(visitados.localizar(ady.getVertice().getElem()) == -1){
                    existe = existeCaminoAux(ady.getVertice(), destino, visitados);
                }

                ady = ady.getSigAdyacente();
            }
        }else{
            existe = true;
        }

        return existe;
    }

    public Lista listarEnProfundidad(){
        Lista visitados = new Lista();
        NodoVert vert = this.inicio;

        while (vert != null) {
            if(visitados.localizar(vert.getElem()) == -1){
                listarEnProfundidadAux(vert, visitados);
            }

            vert = vert.getSigVertice();
        }

        return visitados;
    }

    private void listarEnProfundidadAux(NodoVert vert, Lista visitados){
        NodoAdy ady;

        visitados.insertar(vert.getElem(), visitados.longitud()+1);
        ady = vert.getPrimerAdy();

        while (ady != null) {
            if(visitados.localizar(ady.getVertice().getElem()) == -1){
                listarEnProfundidadAux(ady.getVertice(), visitados);
            }

            ady = ady.getSigAdyacente();
        }
    }

    public Lista listarEnAnchura(){
        Lista visitados = new Lista();
        NodoVert vert = this.inicio;

        while(vert != null){
            if(visitados.localizar(vert.getElem()) == -1){
                listarEnAnchuraAux(vert, visitados);
            }

            vert = vert.getSigVertice();
        }

        return visitados;
    }

    private void listarEnAnchuraAux(NodoVert vert, Lista visitados){
        Cola q = new Cola();
        NodoAdy ady;

        visitados.insertar(vert.getElem(), visitados.longitud()+1);
        q.poner(vert);

        while (!q.esVacia()) {
            q.sacar();
            ady = vert.getPrimerAdy();

            while (ady != null) {
                if(visitados.localizar(ady.getVertice().getElem()) == -1){
                    visitados.insertar(ady.getVertice().getElem(), visitados.longitud()+1);
                    q.poner(ady.getVertice());
                }

                ady = ady.getSigAdyacente();
            }

            vert = (NodoVert) q.obtenerFrente();
        }
    }

    public Lista caminoMasCorto(Object origen, Object destino){
        Lista camino = new Lista();
        NodoVert vertOrigen = null;
        NodoVert vertDestino = null;
        NodoVert aux = this.inicio;
        Lista visitados;

        while (aux != null && (vertOrigen == null || vertDestino == null)) {
            if(aux.getElem().equals(origen)) vertOrigen = aux;
            else if(aux.getElem().equals(destino)) vertDestino = aux;

            aux = aux.getSigVertice();
        }

        if(vertOrigen != null && vertDestino != null){
            visitados = new Lista();
            caminoMasCortoAux(vertOrigen, destino, visitados, camino);
        }

        return camino;
    }

    private void caminoMasCortoAux(NodoVert origen, Object destino, Lista visitados, Lista camino){
        NodoVert vert;
        Cola q = new Cola();
        NodoAdy ady;
        boolean encontrado = false;
        HashMap mapeoDestinoOrigen = new HashMap<>(); // Usado para despues formar el camino, siendo el destino la clave ya que estos se visitan una sola vez

        visitados.insertar(origen.getElem(), 1);
        q.poner(origen);

        while (!q.esVacia() && !encontrado) {
            vert = (NodoVert) q.obtenerFrente();
            q.sacar();
            ady = vert.getPrimerAdy();

            while (ady != null && !encontrado) {
                if(visitados.localizar(ady.getVertice().getElem()) == -1){
                    if(ady.getVertice().getElem().equals(destino)){
                        encontrado = true;
                    }else{
                        visitados.insertar(ady.getVertice().getElem(), 1);
                        q.poner(ady.getVertice());
                    }

                    mapeoDestinoOrigen.put(ady.getVertice().getElem(), vert.getElem());
                }

                ady = ady.getSigAdyacente();
            }
        }

        if(encontrado) juntarCamino(mapeoDestinoOrigen, origen.getElem(), destino, camino);
    }

    private void juntarCamino(HashMap mapeoDestinoOrigen, Object origen, Object destino, Lista camino){
        Object aux = destino;
        
        do {
            camino.insertar(aux, 1);
            aux = mapeoDestinoOrigen.get(aux);
        } while (!origen.equals(aux));
        
        camino.insertar(aux, 1); // Se inserta el ultimo, el origen
    }

    public Lista caminoConMenorEtiqueta(Object origen, Object destino) {
        Lista lista = null;
        NodoVert aux = this.inicio;
        NodoVert vertOrigen = null, vertDestino = null;
        Lista visitados;

        // BUSCO SI EXISTEN LOS VERTICES A Y B
        while (aux != null && (vertOrigen == null || vertDestino == null)) {
            if (aux.getElem().equals(origen))
                vertOrigen = aux;
            else if (aux.getElem().equals(destino))
                vertDestino = aux;

            aux = aux.getSigVertice();
        }

        if (vertOrigen != null && vertDestino != null) {
            visitados = new Lista();
            double[] mejorEtiqueta = { Double.POSITIVE_INFINITY }; // Siendo Double.NEGATIVE_INFINITY el real mas posible, asegurandome que el primer valor que entre sea mayor a este
            lista = auxCaminoConMenorEtiqueta(vertOrigen, destino, visitados, Double.POSITIVE_INFINITY, mejorEtiqueta);   
        }

        if(lista == null) lista = new Lista();
        
        return lista;
    }

    private Lista auxCaminoConMenorEtiqueta(NodoVert n, Object destino, Lista visitados, double etiqMinActual, double[] mejorEtiq) {
        // DESTINO ES DE TIPO OBJECT PORQUE NECESITO EL ELEMENTO PARA EL CASO BASE, EN
        // CAMBIO ORIGEN ES DE TIPO NODOVERT PORQUE NECESITO UN NODO DEL CUAL PARTIR EL
        // METODO AUX
        Lista mejorCamino = null;
        visitados.insertar(n.getElem(), visitados.longitud() + 1);

        if (n.getElem().equals(destino) && etiqMinActual < mejorEtiq[0]) {
            mejorCamino = visitados.clone();
            mejorEtiq[0] = etiqMinActual;  
        } else {
            NodoAdy arco = n.getPrimerAdy();
            while (arco != null) {
                double etiquetaActual = arco.getEtiqueta();
                Object ciudadDestino = arco.getVertice().getElem();

                if (visitados.localizar(ciudadDestino) < 0) {
                    double nuevoMin = Math.min(etiqMinActual, etiquetaActual);
                    Lista aux = auxCaminoConMenorEtiqueta(arco.getVertice(), destino, visitados, nuevoMin, mejorEtiq);

                    if(aux != null) mejorCamino = aux; 
                }

                arco = arco.getSigAdyacente();
            }
        }

        visitados.eliminar(visitados.longitud());
        return mejorCamino;
    }

    public boolean esVacio(){
        return this.inicio == null;
    }

    public DigrafoEtiq clone(){
        DigrafoEtiq clone = new DigrafoEtiq();
        NodoVert vertice = this.inicio;
        NodoVert verticeClone = null;

        // clonar los vertices
        while(vertice != null){
            if(clone.esVacio()){ 
                clone.inicio = new NodoVert(vertice.getElem(), null);
                verticeClone = clone.inicio;
            }else{
                verticeClone.setSigVertice(new NodoVert(vertice.getElem(), null));
                verticeClone = verticeClone.getSigVertice();
            }

            vertice = vertice.getSigVertice();
        }

        clonarArcos(clone);
            
        return clone;
    }

    private void clonarArcos(DigrafoEtiq grafoClone){
        NodoVert vertAux = this.inicio;
        NodoAdy adyAux;
        NodoAdy cloneAdy = null;
        NodoVert cloneVert = grafoClone.inicio;
        NodoVert cloneVertAux;

        while (vertAux != null) {
            adyAux = vertAux.getPrimerAdy();

            while (adyAux != null) {
                cloneVertAux = grafoClone.buscarVertice(adyAux.getVertice().getElem());

                if(cloneVert.getPrimerAdy() == null){
                    cloneVert.setPrimerAdy(new NodoAdy(cloneVertAux, null, adyAux.getEtiqueta()));
                    cloneAdy = cloneVert.getPrimerAdy();
                }else{
                    cloneAdy.setSigAdyacente(new NodoAdy(cloneVertAux, null, adyAux.getEtiqueta()));
                    cloneAdy = cloneAdy.getSigAdyacente();
                }

                adyAux = adyAux.getSigAdyacente(); 
            }

            vertAux = vertAux.getSigVertice();
            cloneVert = cloneVert.getSigVertice();
        }
    }

    public String toString(){
        String grafoStr = "";
        NodoVert vertice = this.inicio;
        NodoAdy auxAdy;

        while (vertice != null) {
            grafoStr += vertice.getElem().toString()+" -> ";
            auxAdy = vertice.getPrimerAdy();
            
            while (auxAdy != null) {
                grafoStr += auxAdy.getVertice().getElem().toString()+" ("+auxAdy.getEtiqueta()+")";
                auxAdy = auxAdy.getSigAdyacente();

                if(auxAdy != null) grafoStr += ", ";
            }

            grafoStr += "\n";

            vertice = vertice.getSigVertice();
        }

        return grafoStr;
    }
}