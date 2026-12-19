
package gui5;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author braml
 */
public class Panel extends JFrame implements ActionListener{
    
    public JLabel lb1, lb2, lb3;
    public JTextField txt1, txt2;
    public JButton btn1;
    public JTable tabla;
    public JScrollPane scroll;
    
    DefaultTableModel modelo;
    
    //contructor de la clase
    public Panel(){
        setLayout(null);
        
        // creando las etiquetas
        lb1 = new JLabel("Crear Usuario");
        lb1.setFont(new Font("Arial",1,20));
        lb1.setBounds(10,10,190,30);
        add(lb1);
        
        lb2 = new JLabel("ID: ");
        lb2.setBounds(10,50,100,30);
        add(lb2);
        
        lb3 = new JLabel("Nombre. ");
        lb3.setBounds(10,90,100,30);
        add(lb3);
        
        //creando los compos de texto 
        txt1 = new JTextField();
        txt1.setBounds(120,50,150,30);
        add(txt1);
        
        txt2 = new JTextField();
        txt2.setBounds(120,90,150,30);
        add(txt2);
        
        // creando los botones
        btn1 = new JButton("Crear");
        btn1.setBounds(120,130,150,30);
        btn1.addActionListener(this);
        add(btn1);
        
        //creando la tabla o model
        modelo = new DefaultTableModel();
        
        String[] id = {"ID","Nombre"};
        modelo.setColumnIdentifiers(id);
        tabla = new JTable(modelo);
        tabla.setBounds(10,50,280,280);
        scroll = new JScrollPane(tabla);
        scroll.setBounds(300,50,280,280);
        add(scroll);
        
    }//fin del contructor

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btn1){
            crearUsuario();
        }
       
    }//fin del metodo actionPerformed
    
    // metodo para mostrar el panel
    public void panel(){
        Panel p = new Panel();
        p.setBounds(0,0,610,400);
        p.setVisible(true);
        p.setLocationRelativeTo(null);
        p.setResizable(false);
        
    }//fin metodo panel
    
    //metodo para crear usuario
    public void crearUsuario(){
        
        String id = txt1.getText().trim();
        String nombre = txt2.getText().trim();
        
        if(id.isEmpty() || nombre.isEmpty()){
            JOptionPane.showMessageDialog(
                    this, "Debe llenar todos los campos",
                    "ERRO",JOptionPane.ERROR_MESSAGE);
        }else {
            try{
                modelo.addRow(new Object[]{id, nombre});
                txt1.setText("");
                txt2.setText("");
                JOptionPane.showMessageDialog(
                        null,"Usuario Creado Correctamente");
                
            }catch(Exception e){
                JOptionPane.showMessageDialog(
                        this,"Error al crear usuario: "+
                                e.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
            }// fin del catch
            
        }// fin del if else
        
    }//fin metodo crear Usuario
}//fin de la clase Panel
