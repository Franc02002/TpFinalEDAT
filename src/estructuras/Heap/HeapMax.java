package estructuras.Heap;

public class HeapMax {
    private Comparable[] heap;
    private static final int TAMANIO = 30;
    private int ultimo;

    public HeapMax(){
        this.heap = new Comparable[TAMANIO];
        this.ultimo = 0;
    }

    public boolean insertar(Comparable elem){
        boolean exito = false;

        if((this.ultimo+1) < TAMANIO){
            this.ultimo++; 
            heap[this.ultimo] = elem;
            subirElem(elem, this.ultimo);

            exito = true;
        }          
        
        return exito;
    }

    private void subirElem(Comparable elem, int posElem){
        boolean subir = true;
        Comparable padre;

        // Mientras no se haya llegado a la raiz o se pueda seguir subiendo
        while (posElem > 1 && subir) {
            padre = heap[(posElem/2)];

            if(padre.compareTo(elem) < 0){
                heap[posElem] = padre; // Baja el padre
                posElem = posElem/2;
                heap[posElem] = elem; // Sube el hijo
            }else{
                subir = false;
            }
        }
    }

    public boolean eliminarCima(){
        boolean exito = false;

        if(!this.esVacio()){
            heap[1] = heap[ultimo]; // Se sube el ultimo elem
            heap[ultimo] = null;
            this.ultimo--;
            bajarElem(1);
            exito = true;
        }

        return exito;
    }

    private void bajarElem(int pos){
        Comparable temp;
        boolean bajar = true;
        int posHijo = pos*2;
        
        while (posHijo <= this.ultimo && bajar) {
            temp = heap[posHijo];

            // Se verifica si tiene otro hijo y si este existe, se comprueba si es mayor que el otro hijo
            if(heap[posHijo+1] != null && heap[posHijo].compareTo(heap[posHijo+1]) < 0){
                posHijo += 1;
                temp = heap[posHijo];
            }

            if(heap[pos].compareTo(temp) < 0){
                heap[posHijo] = heap[pos]; // Se baja el elemento
                heap[pos] = temp; // Sube el hijo que es menor
                pos = posHijo;
                posHijo = pos*2;
            }else{
                bajar = false;
            }
        }
    }

    public Object recuperarCima(){
        return heap[1];
    }

    public boolean esVacio(){
        return this.ultimo == 0;
    }

    public String toString(){
        String str = "";
        Comparable elem, hijo;
        int pos = 1;

        elem = heap[pos];

        while (elem != null) {
            str += elem + " -> ";

            hijo = heap[pos*2];
            if(hijo != null) str += "HI: "+hijo.toString();

            hijo = heap[(pos*2)+1];
            if(hijo != null) str += ", HD: "+hijo.toString();

            str += "\n";

            pos++;
            elem = heap[pos];
        }

        return str;
    }
}
