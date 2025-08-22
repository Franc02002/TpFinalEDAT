
import static org.junit.Assert.assertEquals;
import org.junit.Test;
import controladoresArchivos.CargaDatos;
import estructuras.digrafoEtiquetado.DigrafoEtiq;
import estructuras.linealesDinamicas.Lista;

public class DigrafoEtiqTest {

    @Test
    public void testInserciones() {
        DigrafoEtiq digrafo = new DigrafoEtiq();
        CargaDatos carga = new CargaDatos();
        carga.cargarCiudadesSoloGrafo(digrafo);
        carga.cargarTuberiasSoloGrafo(digrafo);
        // DA ERROR PORQUE 2 NUMEROS LOS ESTA TOMANDO DISTINTOS DE LO QUE SE INGRESA EN
        // EL STRING
        String esperado = """
                VE3011 -> CI3012 (576.6), NE3001 (683.8), MA3003 (852.2), VA3007 (782.3), BO3013 (1109.4), FU3010 (1168.4)
                VA3007 -> MA3003 (1151.7), MO3008 (1371.9), PI3006 (638.3), CC3002 (646.8)
                MA3003 -> CC3002 (1299.4), NE3001 (1358.2), TE3005 (684.3), MO3008 (1211.9), VA3007 (862.5), PI3006 (990.7)
                NE3001 -> RI3009 (842.7), PI3006 (1212.3)
                BO3013 -> NE3001 (1146.2)
                CI3012 -> TE3005 (1465.0), VA3007 (1153.0), BO3013 (1466.0), FU3010 (959.7)
                CC3002 -> MA3003 (1310.7), SO3004 (1301.2), VA3007 (1462.1)
                RI3009 -> NE3001 (866.0), MO3008 (1303.4)
                TE3005 -> MO3008 (680.2), FU3010 (725.9), CC3002 (914.1)
                PI3006 -> SO3004 (746.2)
                MO3008 -> PI3006 (756.1), FU3010 (1083.2), NE3001 (1158.5), TE3005 (1285.2)
                FU3010 -> PI3006 (1381.3)
                SO3004 -> CC3002 (710.2), MA3003 (949.1), MO3008 (1144.5)
                """;

        assertEquals(esperado.toString(), digrafo.toString());

    }

    @Test
    public void testExisteVertice() {
        DigrafoEtiq digrafo = new DigrafoEtiq();
        CargaDatos carga = new CargaDatos();
        carga.cargarCiudadesSoloGrafo(digrafo);
        boolean existeV = digrafo.existeVertice("General Roca");
        assertEquals(false, existeV);
        digrafo.insertarVertice("General Roca");
        existeV = digrafo.existeVertice("General Roca");
        assertEquals(true, existeV);

    }

    @Test
    public void existeCamino() {
        DigrafoEtiq digrafo = new DigrafoEtiq();
        CargaDatos carga = new CargaDatos();
        carga.cargarCiudadesSoloGrafo(digrafo);
        carga.cargarTuberiasSoloGrafo(digrafo);
        boolean existeC = digrafo.existeCamino("FU3010", "CI3012");
        assertEquals(false, existeC);
        digrafo.insertarArco("FU3010", "CI3012", 300);
        existeC = digrafo.existeCamino("FU3010", "CI3012");
        assertEquals(true, existeC);

    }

    @Test
    public void testCaminoMasCorto() {
        DigrafoEtiq digrafo = new DigrafoEtiq();
        CargaDatos carga = new CargaDatos();
        carga.cargarCiudadesSoloGrafo(digrafo);
        carga.cargarTuberiasSoloGrafo(digrafo);
        Lista camino = digrafo.caminoMasCorto("VE3011", "SO3004");
        Lista esperada = new Lista();
        esperada.insertar("VE3011", esperada.longitud() + 1);
        esperada.insertar("NE3001", esperada.longitud() + 1);
        esperada.insertar("PI3006", esperada.longitud() + 1);
        esperada.insertar("SO3004", esperada.longitud() + 1);
        assertEquals(esperada.toString(), camino.toString());

    }

    @Test
    public void testCaminoPorEtiq() {
        DigrafoEtiq digrafo = new DigrafoEtiq();
        CargaDatos carga = new CargaDatos();
        carga.cargarCiudadesSoloGrafo(digrafo);
        carga.cargarTuberiasSoloGrafo(digrafo);
        Lista camino = digrafo.caminoConMenorEtiqueta("VE3011", "FU3010");
        Lista esperada = new Lista();
        esperada.insertar("VE3011", esperada.longitud() + 1);
        esperada.insertar("CI3012", esperada.longitud() + 1);
        esperada.insertar("TE3005", esperada.longitud() + 1);
        esperada.insertar("MO3008", esperada.longitud() + 1);
        esperada.insertar("FU3010", esperada.longitud() + 1);
        assertEquals(esperada.toString(), camino.toString());

    }
}
