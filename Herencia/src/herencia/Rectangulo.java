/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia;

/**
 *
 * @author braml
 */
public class Rectangulo extends Figura{
    
    public Rectangulo(int radio, int ancho, int largo) {
        super(0, ancho, largo);
    }// fin constructor
    
    public void dibujar(){
        System.out.println("Mostrar Rectangulo");
        for(int i = 0; i < largo; i++){
            for(int j = 0; j < ancho; j++){
                System.out.print("* ");
            }// fin for interno
            System.out.println();
        }//fin for externo
        
    }// fin del metodo dibujar
    
}//fin clase Rectangulo
