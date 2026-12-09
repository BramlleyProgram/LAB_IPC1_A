/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buscaminas;

/**
 *
 * @author braml
 */
public class TableroPrincipal {

    public void tableroBasico(String[][] m) {

        String[][] matriz = m;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = "-";
               // System.out.print("[" + matriz[i][j] + "]");
            }//for interno como for anidado
           // System.out.println("");
        }//fin del for externo

    }//fin de metodo TableroBasico

    public void tableroMina(String[][] b) {

        String[][] matriz = b;
        //colar la mina en un solo lugar     [fila][columna] = [*][]
        int fila = (int) (Math.random() * 3);
        int columna = (int) (Math.random() * 3);

        //colar la mina en un solo lugar     [fila][columna] = [][*] (1,2)
        int fila1 = (int) (Math.random() * 3);
        int columna1 = (int) (Math.random() * 3);

        matriz[fila][columna] = "*";
        matriz[fila1][columna1] = "*";

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
               // System.out.print("[" + matriz[i][j] + "]");
            }//for interno como for anidado
            //System.out.println("");
        }//fin del for externo

    }//fin del metodo tablero Mina

    public void imprimirTablero(String[][] x){
        String[][] matriz = x;
        
        for (int i = 0; i < matriz.length; i++) {
            
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("[" + matriz[i][j] + "]");
            }//for interno como for anidado
            System.out.println("");
            
        }//fin del for externo
    }
}//fin de Tablero Principal
