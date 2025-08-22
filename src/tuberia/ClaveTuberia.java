package tuberia;
import java.util.Objects;
//ESTA CLASE FUNCIONARA COMO CLAVE PARA MANEJAR DE MANERA CORRECTA EL HASHMAP
public class ClaveTuberia {
    private  final String nomOrigen;
    private final String nomDestino;

    public ClaveTuberia(String nomOrigen, String nomDestino) {
        this.nomOrigen = nomOrigen;
        this.nomDestino = nomDestino;
    }

    public String getNomOrigen() {
        return nomOrigen;
    }

    public String getNomDestino() {
        return nomDestino;
    }

    // equals y hashCode para que pueda ser usada como clave en HashMap
    //Sobreescribo el equals de manera que verifique correctamente si otra claveTubiera tiene la misma clave
    @Override
    public boolean equals(Object o) { 
        boolean equals = false;
        ClaveTuberia otraClave;

        if(o != null){
            otraClave = (ClaveTuberia) o;
            equals = this.nomOrigen.equals(otraClave.nomOrigen) && this.nomDestino.equals(otraClave.nomDestino);
        }

        return equals;
    }

    @Override
    //Sobreescribo el hashCode para realizar de manera correcta el proceso de darle el HashMap el int para agregar el dato al bucket correcto
    public int hashCode() {
        return Objects.hash(nomOrigen, nomDestino);
    }

    @Override
    public String toString() {
        return "("+this.nomOrigen+", "+this.nomDestino+")";
    }
}
