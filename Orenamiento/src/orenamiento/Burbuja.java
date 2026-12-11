/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package orenamiento;

/**
 *
 * @author braml
 */
public class Burbuja {
    
    int i, j, tmp;
    
    public Burbuja(){
        // estos son los atributos
        this.i=0;
        this.j=0;
        this.tmp =0;        
        
    }//fin del constructor de la clase

    public void ordenamientoBurbuja(int[] a){
        int[] vector = a;
        for(i = 1; i < vector.length; i++){
            for(j = 0; j < vector.length - 1; j++){
                //hago los pasos para intercambiar de posicion cada elemento del vector
                if(vector[j] > vector[j+1]){//                                  0,1
                    tmp = vector[j];// mantiene el primer elemento pos = 0 vev{10,25,...,n}
                    vector[j]= vector[j + 1];
                    vector[j + 1] = tmp;
                }//fin del if
            }//interno}
        }//externo
    }//fin de metodo ordenamientoBurbuja
    
    public void imprimir(int[] a){
        int[] array = a;
        for(int k = 0; k<array.length; k++){
            System.out.print("["+array[k]+"]");
        }//fin del for
        System.out.println();
    }//fin de metodo imprimir
}//fin de la clase Burbuja
