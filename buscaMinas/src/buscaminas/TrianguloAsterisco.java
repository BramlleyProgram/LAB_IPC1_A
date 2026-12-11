/*
 * 
 *             *   
              * *  
             * * *
            * * * *

   size = 4
 espacios = size = 4
feliz navidad = tuki tuki tuki ta

// una matriz inicializada
 int[][] matriz = { {1,2,3},
                    {4,5,6},
                    {7,8,9}};

  1 2 3
  4 5 6
  7 8 9

 1 4 7
 2 5 8
 3 6 9
 */
package buscaminas;

/**
 *
 * @author braml
 */
public class TrianguloAsterisco {

    public void triangulo() {
        for (int i = 1; i <= 4; i++) {

            //controlar los espacios
            for (int j = 4; j > i; j--) {
                System.out.print(" ");
            }//for interno para espacios

            //imprimiendo los *
            for (int t = 1; t <= i; t++) {
                System.out.print("* ");
            }//for interno de asteriscos

            // un salto de linea
            System.out.println();

        }// for externo

        

        // una matriz inicializada
        int[] matriz = {10, 12, 3,21,4,90,5};
        
        // ordenar los elementos de la matriz  ordenamiento burbuja
        int aux;
        for (int i = 0; i <= matriz.length-1; i++) {
            for (int j = 0; j < matriz.length-1; j++) {
                
                if(matriz[j] > matriz[j + 1]){
                   aux = matriz[j];
                   matriz[j]= matriz[j+1];
                   matriz[j+1] = aux;        
                }
            }
            
        }//fin del for externo
        
        for (int i = 0; i < 6; i++) {
            System.out.print("["+matriz[i]+"]");
        }
    }// fin del metodo principal 
}//fin de clase TrianguloAsterisco
