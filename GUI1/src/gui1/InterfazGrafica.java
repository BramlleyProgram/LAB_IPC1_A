package gui1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 *
 * @author braml
 */
public class InterfazGrafica extends JFrame implements ActionListener {

    //aqui creo mis atributos
    public JLabel lb1, lb2, lb3;
    public JTextField txt1, txt2;
    public JButton btn1, btn2;

    // el contructor de la clase
    public InterfazGrafica() {
        setLayout(null);

        // creo mi textos JLabel
        lb1 = new JLabel("Usuario");
        lb1.setBounds(10, 10, 250, 30);
        lb1.setForeground(Color.blue);
        add(lb1);//agregandolo al panel control

        lb2 = new JLabel("Password");
        lb2.setBounds(10, 50, 250, 30);
        lb2.setForeground(Color.blue);
        add(lb2);//agregandolo al panel control

        lb3 = new JLabel();
        ImageIcon imagen = new ImageIcon(getClass().getResource("/gui1/image/ipc.jpg"));
        
        Icon icono = new ImageIcon(
                imagen.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT));
        lb3.setIcon(icono);
        lb3.setBounds(250, 10, 100, 100);
        add(lb3);

        // creando mis campos de texto JTextField
        txt1 = new JTextField();
        txt1.setBounds(90, 10, 150, 30);
        add(txt1);

        txt2 = new JTextField();
        txt2.setBounds(90, 50, 150, 30);
        add(txt2);

        // creando mis botones JButton
        btn1 = new JButton("Cerrar");
        btn1.setBounds(10, 150, 150, 30);
        btn1.addActionListener(this);
        add(btn1);

        // boton para el mensage joptionPane
        btn2 = new JButton("mesaje");
        btn2.setBounds(170, 150, 150, 30);
        btn2.addActionListener(this);
        add(btn2);

    }// fin del contructor

    //creando el metodo actionPerformed
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btn1) {
            System.exit(0);
        } else if (e.getSource() == btn2) {
            JOptionPane.showMessageDialog(null, "Exitos en su parcial de mañana", "Adios", JOptionPane.INFORMATION_MESSAGE);

        }
    }//fin del metodo actionPerformed

    //crear el metodo para mostrar mi panel de control de usuario
    public void panel() {
        InterfazGrafica gui = new InterfazGrafica();

        //creando el panel vacio
        gui.setBounds(0, 0, 400, 400);
        gui.setVisible(true);
        gui.setLocationRelativeTo(null);
        gui.setResizable(false);

    }// fin de metodo panel

}//fin clase Interfaz Grafica
