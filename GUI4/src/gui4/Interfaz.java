package gui4;

import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

public class Interfaz extends JFrame implements ActionListener {

    public JLabel lb1, lb2, lb3, lbResult;
    public JButton btn1, btn2;
    public JTextField txt1, txt2;

    public Interfaz() {
        setLayout(null);

        //crear label etiquetas
        lb1 = new JLabel("numero 1");
        lb1.setBounds(10, 10, 150, 30);
        lb1.setFont(new Font("Italic", 1, 14));
        add(lb1);

        lb2 = new JLabel("numero 2");
        lb2.setBounds(10, 60, 150, 30);
        lb2.setFont(new Font("Italic", 1, 14));
        add(lb2);

        lb3 = new JLabel("0");
        lb3.setBounds(90, 90, 150, 30);
        lb3.setFont(new Font("Italic", 1, 20));
        add(lb3);

        lbResult = new JLabel("Resultado: ");
        lbResult.setBounds(10, 90, 150, 30);
        lbResult.setFont(new Font("Italic", 1, 14));
        add(lbResult);

        // ceando los campos de texto 
        txt1 = new JTextField();
        txt1.setBounds(90, 10, 100, 30);
        txt1.setFont(new Font("Italic", 0, 16));
        add(txt1);

        txt2 = new JTextField();
        txt2.setBounds(90, 60, 100, 30);
        txt2.setFont(new Font("Italic", 1, 16));
        add(txt2);

        // creando los botones
        btn1 = new JButton("Mostrar");
        btn1.setBounds(105, 150, 150, 30);
        btn1.addActionListener(this);
        add(btn1);

    }//fin del constructor

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btn1) {
            resultado();
        }
    }//fin del metodo actionPerformed

    //crear funcion para mostrar los resultados de las operaciones
    public void resultado() {
        Operaciones opera = new Operaciones();
       
        int num1 = Integer.parseInt(txt1.getText());//obteniendo la cadena del campo de texto txt1
        int num2 = Integer.parseInt(txt2.getText());
        int resultado = opera.sumar(num1, num2);
        
        lb3.setText(String.valueOf(resultado));     
        
    }//fin del metodo resultado
    //creando el panel

    public void panel() {

        Interfaz gui = new Interfaz();
        gui.setBounds(0, 0, 400, 400);
        gui.setVisible(true);
        gui.setResizable(false);
        gui.setLocationRelativeTo(null);

    }// fin del metodo panel
}//fin clase Interfaz
