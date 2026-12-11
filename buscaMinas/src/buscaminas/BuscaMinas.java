/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buscaminas;

import java.util.Scanner;

/**
 *
 * @author braml
 */
public class BuscaMinas {
    
    public static void main(String[] args) {
        
        TableroPrincipal matix = new TableroPrincipal();
        TrianguloAsterisco tree = new TrianguloAsterisco();
        // declarar una matriz para mi tablero principal
        String[][] tablero = new String[4][4];
        matix.tableroBasico(tablero);// aqui se esta rellenado con -
        
        System.out.println("======================");
        
        matix.tableroMina(tablero); // se estan colocando las minas
        
              System.out.println("======================");
        matix.imprimirTablero(tablero);
        
        System.out.println("=========== F E L I Z  N A V I D A D ===========");
        tree.triangulo();
        
    }//find del metodo main
}// fin de clase Buscaminas

/*
 for se utiliza cuando ya se sabe el tamaño que se quiere iterar  100
 while(true)  true = false    opcion != 3 1 2 5 3

do{
  instrucciones;
}while(true);
*/