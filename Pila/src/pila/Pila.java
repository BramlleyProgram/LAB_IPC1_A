
package pila;

/**
 *
 * @author braml
 */
public class Pila {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Stack pila = new Stack(5);
        
        pila.push(6);
        pila.push(12);
        pila.push(13);
        
        System.out.println("Tamanio de la Pila: "+ pila.tamanioPila());
        System.out.println("Cima de la Pila "+ pila.cimaPila());
        
        while(!pila.estaVAcia()){
            System.out.println("Elementos extraido: "+"[" + pila.pop()+"]");
        }//fin del while
        
        System.out.println("Pila vacia :"+ pila.estaVAcia());
    }//fin del metodo principal
    
}//fin de la clase Pila

