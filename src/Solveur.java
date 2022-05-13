import java.util.ArrayList;

public class Solveur {
    
    public static void resoudGrille (Grille g) {
        int count = 0;
        int lig = g.getLig();
        int col = g.getCol();
        for (int i = 0; i < lig; i++) {
            for (int j = 0; j < col; j++) {
                if ( (g.getCase(i, j).getType() == Case.Type.INPUT) && g.getCase(i, j).getChiffre() == null) {
                    count++;
                }
            }
        }
        if (count == 0 && verifGrille(g)) {
            System.out.println("J'ai fini !");
            for (int i = 0; i < lig; i++) {
                for (int j = 0; j < col; j++) {
                    if ( (g.getCase(i, j).getType() == Case.Type.INPUT)) {
                        int ecrire = g.getCase(i, j).getChiffre();
                        System.out.println(ecrire);
                    }
                }
            }
          
        }
        else if (count != 0) {
            int i = 0;
            int j = 0;
            while ((g.getCase(i, j).getType() != Case.Type.INPUT) || g.getCase(i, j).getChiffre() != null) {
                while (j < col && ((g.getCase(i, j).getType() != Case.Type.INPUT) || g.getCase(i, j).getChiffre() != null) ) {
                    j++;
                }
                if (j == 4) {
                    i++;
                    j = 0;
                }
                
            }
            Case amodif = g.getCase(i, j);
            int[] valeurs = {1, 2, 3, 4, 5, 6, 7, 8, 9};  
            for (int k = 0; k < 9; k++) {
                amodif.setChiffre(valeurs[k]);
                resoudGrille(g);
            }       
        }       
    }   

    public static boolean verifGrille (Grille g) {
        //juste vérifie les sommes des lignes et des colonnes
        int lig = g.getLig();
        int col = g.getCol();

        for(int i = 0; i < lig; i++) {
            for (int j = 0; j < col ; j++) {
                if (g.getCase(i, j).getType() == Case.Type.SOMME) {
                    Integer sommeCol = g.getCase(i, j).getSommeCol();
                    Integer sommeLig = g.getCase(i, j).getSommeLig();
                    if (sommeCol != null) {
                        int somme = 0;
                        ArrayList<Integer> chiffres = new ArrayList<Integer>();
                        for(int k = i + 1; k < lig; k++) {
                            if (g.getCase(k, j).getType() != Case.Type.SOMME && g.getCase(k, j).getType() != Case.Type.NOIR) {
                                if(chiffres.contains(g.getCase(k, j).getChiffre())) return false;
                                chiffres.add(g.getCase(k, j).getChiffre());
                                somme += g.getCase(k, j).getChiffre();
                            }
                            else k = lig;                        
                        }
                        if (somme != sommeCol) return false;
                    }
                    if (sommeLig != null) {
                        int somme = 0;
                        ArrayList<Integer> chiffres = new ArrayList<Integer>();
                        for(int k = j + 1; k < col && g.getCase(i, k).getType() != Case.Type.SOMME; k++) {
                            if (g.getCase(i, k).getType() != Case.Type.SOMME && g.getCase(i, k).getType() != Case.Type.NOIR) {
                                if(chiffres.contains(g.getCase(i, k).getChiffre())) return false;
                                chiffres.add(g.getCase(i, k).getChiffre());
                                somme += g.getCase(i, k).getChiffre();
                            }
                            else k = col;
                        }
                        if (somme != sommeLig) return false;
                    }
                }
            }
        }
        return true;
    }
}
