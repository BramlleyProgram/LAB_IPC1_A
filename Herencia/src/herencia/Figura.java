/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia;
/**
 *
 * @author bramlley
 */
// es la clase padre
public class Figura {
    protected int radio; // POO atributo de la clase
    protected int ancho; // POO atributo de la clase
    protected int largo; // POO atributo de la clase
    
    // constructor de la clase
    public Figura(int radio, int ancho, int largo){
        this.radio = radio;
        this.ancho = ancho;
        this.largo = largo;
        
    }//fin del constructor con parametros
    
    /* un metodo que me devuelva un mensaje
      aca usamos polimorfismo
    */
    public void dibujar(){
        System.out.println("Mostrar Fijura");
    }//fin del metodo dibujar
    
}//fin de la clase Figura
