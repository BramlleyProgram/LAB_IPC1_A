/*
 * 
 *             *   
              * *  
             * * *
            * * * *

   size = 4
 espacios = size = 4
feliz navidad = tuki tuki tuki ta
 */
package buscaminas;

/**
 *
 * @author braml
 */
public class TrianguloAsterisco {
    
    public void triangulo(){
            for(int i = 1; i <= 4; i++){
                
                //controlar los espacios
                for(int j = 4; j > i; j--){
                    System.out.print(" ");
                }//for interno para espacios
                
                for(int t = 1; t <= i; t++){
                    System.out.print("* ");
                }//for interno de asteriscos
                System.out.println();
    
            }// for externo
    }


    
}
