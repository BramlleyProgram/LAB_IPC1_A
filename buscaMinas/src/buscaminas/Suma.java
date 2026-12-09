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
public class Suma {
    // secrea una funcion del tipo entero (int) que recibe 2 parametros para sumar
    
    public int Suma(int a, int b){
        return a + b;
    }//fin funcion Suma
      


// esto estaba en el metodo main
    public void Main(){
                /* pedir datos al usuario, Scanner */
        Scanner opcionTeclado = new Scanner(System.in);
        Suma sumar = new Suma();
        
        String nombre = "";
        int semestreActual = 0;
        int num1 = 16, num2 = 9;
        int result = sumar.Suma(num1, num2);// sus parametros son por referencia
        
        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingrese su nombre: ");
        nombre = teclado.nextLine();

        System.out.println("Ingrese numero de semestre: " + semestreActual);
        semestreActual = teclado.nextInt();

        System.out.println("nombre: " + nombre + " semestre: " + semestreActual);

        int resultado = result;
        System.out.println("El resultado de la suma es: " + resultado);

        // declarar un vector
        // tipo = int  double  integer char  String long byte boolean
        // id = nombre  edad miVariable ;
        int[] vectr = {15, 45, 99, 13};
        int vec, matriz[], b;

        int[] vector = new int[3];
        System.out.println("[" + vectr[0] + "]");

        // declaracion de matriz
        int[][] matrix = {{1, 2, 3},
        {4, 5, 6},
        {7, 8, 9}};

        int[][] ma = new int[3][3];
        /*
         funcion retorna un valor (int, double, Sting, char.....)
         metodo no retorna ningun valo (void)
         funciones y los metodos tienen parametros 
         los parametros son de 2 tipo (el parametro por referencia y el parametro por valor)
         
         public int suma(int a, int b){ sentencias: return}
         public void suma(int a){ sentencias: msg}

    parametro por valor  public void suma(100)

    int b = 15;  
    parametro por referencia  public void suma(b)
    public void tableroPrincipal(int matriz[][])
       
         */
        // creacion de menu con pedir datos al usuario

        Menu menuPrincipal = new Menu();
        menuPrincipal.menu();

        /*
       menu de juego basico
       menu de juego intermedio
       menu de juego avanzado 
         */
    }
}//fin de la clase Suma
