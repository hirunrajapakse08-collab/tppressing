/*Hirun
gaetan
Prestation : classe abstraite, mère des prestations (express, standard, intensive)
13/11/2026
*/
package tdtp3hg;

public abstract class Prestation {
    private char categorie;

    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    public char getCategorie() {
        return categorie;
    }

    // colonne du tableau de tarifs : A -> 0, B -> 1, C -> 2
    protected int colonne() {
        return categorie - 'A';
    }

   
    public double lavage(double[][] tabTarifs) {
        return tabTarifs[0][colonne()];
    }

    
    public double sechage(double[][] tabTarifs) {
        return tabTarifs[1][colonne()];
    }

    
    public double detachage(double[][] tabTarifs) {
        return 0;
    }
}

    