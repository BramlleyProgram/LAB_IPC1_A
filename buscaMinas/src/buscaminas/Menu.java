/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buscaminas;

import java.util.Scanner;

/**
 *
 * @author braml
 */
public class Menu {

    public void menu() {
        OpcionUno op = new OpcionUno();
        menuBasico m = new menuBasico();
        Scanner opcionTeclado = new Scanner(System.in);
        int opcion = 0;
                     
        while (opcion != 3) {

            String menu = """
                |-----------------|      
                |  [1]. basico  |
                |  [2]. intermedio      |
                |  [3]. salir     |
                |-----------------|
                  """;
            System.out.println(menu);
            opcion = opcionTeclado.nextInt();
            System.out.println("ingrese opcion:");
            
            switch (opcion) {
                case 1:                    
                    System.out.println("Tablero Principal");
                    op.msg();
                    break;

                case 2:

                    System.out.println("-----------------------");
                    System.out.println("Resultado de la Suma: ");
                    System.out.println("-----------------------");
                    m.tablero1();

                    break;

                case 3:
                    System.out.println("Saliendo del sistema .....");
                    break;

                default:
                    System.out.println("Opcion Incorrecta ");
                    break;
            }//fin del switch

        }// fin del while

    }

}
