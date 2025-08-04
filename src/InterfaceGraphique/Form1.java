package InterfaceGraphique;
//
import javax.swing.*;
import java.awt.*;

import static java.awt.SystemColor.text;
public class Form1 extends JFrame {
//    construteur
    public  Form1(){
        this.setTitle("Ma premiere  fenetre" );
        this.setSize( 300, 200 );
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
          this.setUndecorated(true);

//        on definir le layout a utuliser

        this.setLayout(new BorderLayout());
        JPanel pan =new JPanel();
        pan.setLayout(new BorderLayout());
        JButton button1=new JButton("text:envoyer");

//        ajouer les boutons au pan


        JButton button=new JButton("text envoye");
        button1.setText("");
        JButton button2=new JButton();
        button2.setText("Annuler");
//        ajouter les boutons au pam

        pan.add(button1);
//        ajou des label et tex
        JLabel lnom=new JLabel("text");
        Container lNom = null;
        lNom.setFont(Font.getFont("police"));
        JTextField tNom=new JTextField( 20);


    }



}
