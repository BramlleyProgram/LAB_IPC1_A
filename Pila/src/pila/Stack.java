
package pila;

/**
 *
 * @author braml
 */
public class Stack {
    int[] vectorPila;
    int tope;
    
    //constructor de la clase
    public Stack(int tamanio){
       
        vectorPila = new int[tamanio]; //vectorPila[].length - 1;
        tope = -1;
        
    }//fin del constructor 
    
    //metodo push o insertar
    public void push(int valor){
        tope++;
        vectorPila[tope] = valor;
    }//fin del metodo insertar
    
    //metodo pop o eliminar
    public int pop(){
        int sacarSima = vectorPila[tope]; // tope = 0,1,2
        tope--;
        return sacarSima;
    }//fin del metodo pop                 //        5,15,11
    
    public boolean estaVAcia(){
        return tope == -1;
    }//fin metodo esta Vacia
    
    //metodo para saber si mi pila esta llena
    public boolean estaLLena(){
        return tope == vectorPila.length-1;
    }// fin metodo estaLLena
    
    //metodo para mostrar lo que esta en la cima de la pila
    public int cimaPila(){
        return vectorPila[tope];
    }// fin metodo cimaPila
    
    //metodo para el tamaño de la pila
    public int tamanioPila(){
        return vectorPila.length;
    }//fin del metodo tamanioPila
    
}//fin de clase Stack
