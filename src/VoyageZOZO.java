import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VoyageZOZO extends JFrame {
    private JLabel lNom, lSex, lTaille, lCheveux, lIcon;
    private JTextField tNom, tTaille,tEnvoyer;
    private JComboBox cSex, cCheveux;
    private JButton bOk, bAnnuler;
    private JRadioButton rTranche1, rTranche2, rTranche3, rTranche4;


    //   declaration container
    public JPanel
            container = new JPanel();

    public VoyageZOZO() {
        this.setTitle("coucou les zeros");
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setContentPane(container);
        initComportement();

        this.setVisible(true);
    }

    private void initComportement() {

//---------------------------panel de l

        JPanel panIcon = new JPanel();
        lIcon = new JLabel(new ImageIcon("images/img.png"));
        panIcon.setPreferredSize(new Dimension(200,150));
        panIcon.setBackground(Color.getColor("white"));
        panIcon.add(lIcon);

// --------------------------panel du nom---------------------------------------
        JPanel panNom = new JPanel();
        panNom.setPreferredSize(new Dimension(220, 60));
        panNom.setBorder(BorderFactory.createTitledBorder("nom du personnage"));
        lNom = new JLabel("saisi nom");
        tNom = new JTextField();
        tNom.setPreferredSize(new Dimension(100, 30));

        panNom.add(lNom);
        panNom.add(tNom);
//--------------------------panel du sexe--------------------------------------
        JPanel panSex = new JPanel();
        panSex.setBackground(Color.white);
        panSex.setPreferredSize(new Dimension(220, 60));
        panSex.setBorder(BorderFactory.createTitledBorder("sexe du personnage"));
        lSex = new JLabel("Sexe");
        cSex = new JComboBox();
        cSex.addItem("Masculin");
        cSex.addItem("Feminin");

        panSex.add(lSex);
        panSex.add(cSex);

        JPanel panEnvoyer=new JPanel();
        panEnvoyer.setBackground(Color.blue);
        panEnvoyer.setPreferredSize(new Dimension());
        panEnvoyer.setBorder(BorderFactory.createTitledBorder("Envoyer"));
        JPanel panCenter = new JPanel();
        panCenter.add(panNom);
        panCenter.add(panSex);




        JPanel panButton = new JPanel();
        bOk = new JButton("ok");
        bOk.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("vous avez cliquez sur Ok");




            }
        });

        bAnnuler = new JButton("Annuler");
        bAnnuler.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("vous avez cliquer sur Annuler");
            }


        });
        panButton.add(bOk);
        panButton.add(bAnnuler);

        container.add(panIcon,BorderLayout.WEST);
        container.add(panCenter,BorderLayout.CENTER);
        container.add(panButton, BorderLayout.SOUTH);




    }

}