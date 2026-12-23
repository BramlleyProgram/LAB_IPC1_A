/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia;

/**
 *
 * @author braml
 */
public class Poligono extends Figura {
    
    public Poligono(int radio, int ancho, int largo) {
        super(0, 0, largo);// esto es el padre
    }// fin del constructor
    
   public void dibujar(){
       System.out.println("Mostrar Poligono");
       
       for(int i = 1; i <= largo; i++){
           for(int j = 1; j <= i; j++){
               System.out.print("* ");
           }//fin del for interno
           System.out.println();
       }//fin for externo
   }// fin metodo dibujar
    
}// fin de la clase Figura
