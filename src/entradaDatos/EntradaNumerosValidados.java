package entradaDatos;

import java.util.Scanner;

public class EntradaNumerosValidados {
    public static int enteroMayorIgualA(Scanner sc, int limite){
        int nro;

        do {
            nro = sc.nextInt();
            sc.nextLine();
            if(nro < limite) System.out.println("Ingresar un valor válido (Mayor o igual a "+limite+")");
        } while (nro < limite);

        return nro;
    }

    public static double decimalMayorIgualA(Scanner sc, double limite){
        double nro;

        do {
            nro = sc.nextDouble();
            sc.nextLine();
            if(nro < limite) System.out.println("Ingresar un valor válido (Mayor o igual a "+limite+")");
        } while (nro < limite);

        return nro;
    }

    public static double decimalMayorA(Scanner sc, double limite){
        double nro;

        do {
            nro = sc.nextDouble();
            sc.nextLine();
            if(nro <= limite) System.out.println("Ingresar un valor válido (Mayor a "+limite+")");
        } while (nro <= limite);

        return nro;
    }
}
