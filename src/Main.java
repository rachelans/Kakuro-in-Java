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

        JPanel panelppal = new JPanel();
        panelppal.setSize(600, 800);
        panelppal.setLayout(new BorderLayout());

        JPanel panelgrid = new JPanel();

        panelgrid.setLayout(new GridLayout(5,4));


        for(int i = 0; i < 5; i++) {
            for(int j = 0; j < 4; j++) {
                JPanel panel = new JPanel();
                switch (sujet.getCase(i, j).getType()) {
                    case NOIR:
                        panel.setBackground(Color.BLACK);
                        break;
                    case CHIFFRE:
                        panel.setBackground(Color.GRAY);
                        JLabel chiffre = new JLabel(sujet.getCase(i, j).getChiffre().toString());
                        panel.add(chiffre);
                        break;
                    case INPUT:
                        panel.setBackground(Color.WHITE);
                        JTextField input = new JTextField(1);
                        final int posx = i;
                        final int posy = j;
                        input.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                if (input.getText() == "") sujet.getCase(posx, posy).setChiffre(null);
                                else {
                                    sujet.getCase(posx, posy).setChiffre(Integer.parseInt(input.getText()));
                                }
                                System.out.println(input.getText());
                            }
                        });

                        panel.add(input);
                        break;
                    case SOMME:
                        panel.setBackground(Color.GRAY);
                        JLabel somme = new JLabel(sujet.getCase(i, j).getSommeCol().toString() + "\\" + sujet.getCase(i, j).getSommeLig().toString());
                        panel.add(somme);
                        break;
                    default:
                        panel.setBackground(Color.RED);
                        break; 
                }

                panelgrid.add(panel);
            }
        }

        JPanel boutons = new JPanel();


        JButton resoudre = new JButton("Résoudre");
        resoudre.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Solveur.resoudGrille(sujet);
            }
        });

        JButton verifier = new JButton("Vérifier");
        verifier.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Solveur.verifGrille(sujet)) {
                    verifier.setText("C'est gagné !");
                }
                else {
                    verifier.setText("Essaye encore...");
                }
            }
        });


        boutons.add(resoudre);
        boutons.add(verifier);
        panelppal.add(panelgrid);
        panelppal.add(boutons, BorderLayout.SOUTH);
        frame.add(panelppal);
        frame.setVisible(true);

    }

}