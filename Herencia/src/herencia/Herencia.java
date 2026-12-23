
package herencia;

/**
 *
 * @author braml
 */
public class Herencia {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] billy) {
        // polimorfismo
        Figura circulo = new Circulo(4,0,0);
        Figura rectangulo = new Rectangulo(0,8,4);
        Figura poligono = new Poligono(0,0,5);
        
        circulo.dibujar();
        System.out.println("----------------");
        rectangulo.dibujar();
        System.out.println("-----------------");
        poligono.dibujar();
        
        
        
    }// fin del metodo principal main
    
}// fin de la clase Herencia
