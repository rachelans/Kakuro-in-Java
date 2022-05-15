import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class Main {


    public static void main(String[] args) {

        Grille sujet = Grille.grilleSujet();

        JFrame frame = new JFrame("Kakuro");

        

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 800);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);



        frame.add(affiche(5,4, sujet));
        frame.setVisible(true);
        

    }

    public static JPanel affiche(int lig, int col, Grille grille) {

        JPanel panelppal = new JPanel();
        panelppal.setSize(600, 800);
        panelppal.setLayout(new BorderLayout());

        JPanel panelGrid = afficheGrille(lig, col, grille);
        JPanel boutons = new JPanel();

        panelppal.add(panelGrid);

        JButton verifier = new JButton("Vérifier");
        verifier.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Solveur.verifGrille(grille)) {
                    verifier.setText("C'est gagné !");
                }
                else {
                    verifier.setText("Essaye encore...");
                }
            }
        });

        JButton resoudre = new JButton("Résoudre");
        resoudre.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Solveur.resoudGrille(grille);
                // panelppal.remove(panelGrid);
                // JPanel panelfini = afficheGrille(lig, col, grille);
                // panelppal.add(panelfini);
            }
        });


        boutons.add(resoudre);
        boutons.add(verifier);

        panelppal.add(boutons, BorderLayout.SOUTH);
        return panelppal;
    }

    public static JPanel afficheGrille(int lig, int col, Grille grille) {

        JPanel panelgrid = new JPanel();

        panelgrid.setLayout(new GridLayout(lig,col));


        for(int i = 0; i < lig; i++) {
            for(int j = 0; j < col; j++) {
                JPanel panel = new JPanel();
                switch (grille.getCase(i, j).getType()) {
                    case NOIR:
                        panel.setBackground(Color.BLACK);
                        break;
                    case CHIFFRE:
                        panel.setBackground(Color.GRAY);
                        JLabel chiffre = new JLabel(grille.getCase(i, j).getChiffre().toString());
                        panel.add(chiffre);
                        break;
                    case INPUT:
                        panel.setBackground(Color.WHITE);
                        JTextField input = new JTextField(1);
                        final int posx = i;
                        final int posy = j;
                        if (grille.getCase(posx, posy).getChiffre() != null) {
                            input.setText(grille.getCase(posx, posy).getChiffre().toString());
                        }
                        input.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                if (input.getText() == "") {
                                    grille.getCase(posx, posy).setChiffre(null);
                                }
                                else {
                                    grille.getCase(posx, posy).setChiffre(Integer.parseInt(input.getText()));
                                }
                                System.out.println(input.getText());
                            }
                        });

                        panel.add(input);
                        break;
                    case SOMME:
                        panel.setBackground(Color.GRAY);
                        JLabel somme = new JLabel(grille.getCase(i, j).getSommeCol().toString() + "\\" + grille.getCase(i, j).getSommeLig().toString());
                        panel.add(somme);
                        break;
                    default:
                        panel.setBackground(Color.RED);
                        break; 
                }
                panelgrid.add(panel);
            }
        }
        return panelgrid;
    }

}