

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import estructuras.diccionario.Diccionario;

public class DiccionarioTest {
    public String strNodoEsperado(Object nodo, int altura, Object izq, Object der){
        String resultadoEsperado = nodo+" (alt: "+altura+") -> HI: "+izq+" HD: "+der+"\n";

        return resultadoEsperado;
    }

    @Test
    public void testInserciones(){
        Diccionario diccionario = new Diccionario();
        String diccEsperado;

        diccionario.insertar(76, 76);
        diccionario.insertar(30, 30);
        diccionario.insertar(85, 85);
        diccionario.insertar(40, 40);
        diccionario.insertar(50, 50); // genera rotación simple izq
        diccionario.insertar(45, 45); // rotación doble der-izq
        diccionario.insertar(60, 60);
        diccionario.insertar(55, 55);
        diccionario.insertar(57, 57); // rotación doble izq-der
        diccionario.insertar(10, 10);
        diccionario.insertar(5, 5); // rotación simple der

        diccEsperado = 
        strNodoEsperado(50, 3, 40, 76)+
        strNodoEsperado(40, 2, 10, 45)+
        strNodoEsperado(10, 1, 5, 30)+
        strNodoEsperado(5, 0, "-", "-")+
        strNodoEsperado(30, 0, "-", "-")+
        strNodoEsperado(45, 0, "-", "-")+
        strNodoEsperado(76, 2, 57, 85)+
        strNodoEsperado(57, 1, 55, 60)+
        strNodoEsperado(55, 0, "-", "-")+
        strNodoEsperado(60, 0, "-", "-")+
        strNodoEsperado(85, 0, "-", "-")
        ;

        assertEquals(diccEsperado, diccionario.toString());
    }

    @Test
    public void testEliminaciones(){
        Diccionario diccionario = new Diccionario();
        String diccEsperado;

        diccionario.insertar(50, 50);
        diccionario.insertar(40, 40);
        diccionario.insertar(76, 76);
        diccionario.insertar(10, 10);
        diccionario.insertar(43, 43);
        diccionario.insertar(57, 57);
        diccionario.insertar(85, 85);
        diccionario.insertar(5, 5);
        diccionario.insertar(30, 30);
        diccionario.insertar(55, 55);
        diccionario.insertar(60, 60);

        diccionario.eliminar(85); // elim nodo hoja, rotacion derecha sobre 76
        diccionario.eliminar(50); // elim nodo con 2 hijos, candidato es nodo hoja, RD der sobre 40
        diccionario.insertar(51, 51);
        diccionario.eliminar(57); // elim nodo con 2 hijos, candidato es nodo con un unico hijo
        diccionario.eliminar(55); // genera rotacion doble der-izq

        diccEsperado = 
        strNodoEsperado(43, 3, 10, 60)+
        strNodoEsperado(10, 2, 5, 40)+
        strNodoEsperado(5, 0, "-", "-")+
        strNodoEsperado(40, 1, 30, "-")+
        strNodoEsperado(30, 0, "-", "-")+
        strNodoEsperado(60, 1, 51, 76)+
        strNodoEsperado(51, 0, "-", "-")+
        strNodoEsperado(76, 0, "-", "-");

        assertEquals(diccEsperado, diccionario.toString());
    } 
}
