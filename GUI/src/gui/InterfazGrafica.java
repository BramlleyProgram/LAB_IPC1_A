
package gui;
import javax.swing.*;
/**
 *
 * @author braml
 */
public class InterfazGrafica extends JFrame{
    
    // el constructor de la clase sin parametros
    public InterfazGrafica(){
        setLayout(null);
        
        
    }// fin del contructor
    
    //crear el metodo para mostrar mi panel de control de usuario
    public void panel(){
        InterfazGrafica gui = new InterfazGrafica();
        
        //creando el panel vacio
        gui.setBounds(0,0,400,400);
        gui.setVisible(true);
        gui.setLocationRelativeTo(null);
        gui.setResizable(false);
        
    }// fin de metodo panel
    
}//fin clase Interfaz Grafica
