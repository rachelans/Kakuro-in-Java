public class Grille {

    //Atributs
    private Case[][] tabCases;
    private int lig = 0;
    private int col = 0;

    //Constructeurs
    public Grille (int lig, int col) {
        tabCases = new Case[lig][col];
        this.lig = lig;
        this.col = col;
    }

    //Méthodes
    public static Grille grilleSujet() {
        Grille sujet = new Grille (5,4);

        sujet.tabCases[0][2] = Case.newSomme(25, 0);
        sujet.tabCases[0][3] = Case.newSomme(2, 0);  
        sujet.tabCases[1][1] = Case.newSomme(5, 8);
        sujet.tabCases[2][0] = Case.newSomme(0, 11); 
        sujet.tabCases[2][3] = Case.newSomme(5, 0);   
        sujet.tabCases[3][0] = Case.newSomme(0, 15);
        sujet.tabCases[4][1] = Case.newSomme(0, 3);

        sujet.tabCases[3][1] = Case.newChiffre(2);
        sujet.tabCases[2][2] = Case.newChiffre(8);

        sujet.tabCases[1][2] = Case.newVide();
        sujet.tabCases[1][3] = Case.newVide();
        sujet.tabCases[2][1] = Case.newVide();
        sujet.tabCases[3][2] = Case.newVide();
        sujet.tabCases[3][3] = Case.newVide();
        sujet.tabCases[4][2] = Case.newVide();
        sujet.tabCases[4][3] = Case.newVide();

        sujet.tabCases[0][0] = Case.newNoire();
        sujet.tabCases[0][1] = Case.newNoire();
        sujet.tabCases[1][0] = Case.newNoire();
        sujet.tabCases[4][0] = Case.newNoire();

        return sujet;
    }

    public Case getCase(int lig, int col) {
        return this.tabCases[lig][col];
    }

    public int getLig() {
        return lig;
    }

    public int getCol() {
        return col;
    }
}
