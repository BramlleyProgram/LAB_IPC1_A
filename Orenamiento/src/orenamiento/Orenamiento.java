
package orenamiento;

/**
 *
 * @author braml
 */
public class Orenamiento {

    public static void main(String[] args) {
     //secrea el objeto = una istancia de una clase
     Burbuja b = new Burbuja();
     int[] vec = {5,15,96,3,1,78,99};
     
        System.out.println("------- vector ordenado ---------");
        b.ordenamientoBurbuja(vec);
        b.imprimir(vec);
     
    }
    
}
