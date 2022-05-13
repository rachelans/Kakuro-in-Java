public class Case {

    //Attributs
    public enum Type {INPUT, NOIR, SOMME, CHIFFRE};
    private final Type type;
    private Integer chiffre = null;
    private Integer sommeLig = null;
    private Integer sommeCol = null;

    //Constructeurs
    private Case () {
        this.type = Type.NOIR;
    }

    private Case (Type type) {
        this.type = type;
    }

    //Méthodes
    public static Case newNoire() {
        return new Case();
    }

    public static Case newVide() {
        return new Case(Type.INPUT);
    }

    public static Case newChiffre(int chiffre) {
        Case caseChiffre =  new Case(Type.CHIFFRE);
        caseChiffre.chiffre = chiffre;
        return caseChiffre;
    }

    public static Case newSomme(int sommeCol, int sommeLig) {
        Case caseSomme = new Case(Type.SOMME);
        caseSomme.sommeCol = sommeCol;
        caseSomme.sommeLig = sommeLig;
        return caseSomme;
    }

    public Type getType() {
        return type;
    }

    public boolean isType(Type x) {
        if (this.getType() == x) return true;
        return false;
    }

    public Integer getChiffre() {
        return chiffre;
    }

    public Integer getSommeCol() {
        return sommeCol;
    } 
    
    public Integer getSommeLig() {
        return sommeLig;
    }

    public void setChiffre(Integer chiffre) throws IllegalArgumentException {
        if (this.type != Type.INPUT) {
            throw new IllegalArgumentException("Mauvais type de Case => type attendu : INPUT");
        }
        this.chiffre = chiffre;
    }
}
