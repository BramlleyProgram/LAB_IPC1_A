/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia;

/**
 *
 * @author braml
 */
public class Circulo extends Figura {
    
    //constructor de la clase
    public Circulo(int radio, int ancho, int largo){
        super(radio,0,0);        
    }//fin del constructor

          
    @Override
    public void dibujar(){
        for(int y = -radio; y <= radio; y++){
            for(int x = -radio; x<= radio; x++){
                if(x * x + y * y <= radio * radio){
                    System.out.print("* ");
                }else{
                    System.out.print(" ");
                }//fin del else
            }//fin for interno
            System.out.println();
        }// fin for externo
    }//fin metodo dibujar
}//fin clase circulo
