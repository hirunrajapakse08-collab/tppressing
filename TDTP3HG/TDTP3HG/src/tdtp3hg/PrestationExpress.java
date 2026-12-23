/*Hirun
gaetan
PrestationExpress : prestation express (lavage + séchage, repassage en option)
13/11/2026
*/
package tdtp3hg;

public class PrestationExpress extends Prestation {
    private boolean repassage;

    public PrestationExpress(char categorie, boolean repassage) {
        super(categorie);
        this.repassage = repassage;
    }

    // prix total : lavage + séchage, plus le repassage si le client le demande
    public double nettoyage(double[][] tabTarifs) {
        double prix = lavage(tabTarifs) + sechage(tabTarifs);
        if (repassage) {
            prix += tabTarifs[3][colonne()];
        }
        return prix;
    }

    // ligne écrite dans le fichier des dépôts : catégorie, repassage
    public String versFichier() {
        return getCategorie() + " : " + repassage;
    }

    @Override
    public String toString() {
        return "Express, " + super.toString() + ", repassage : " + repassage;
    }
}