/*Hirun
gaetan
PrestationStandard : prestation pour vêtements tachés (détachage + lavage + séchage + repassage)
13/11/2026
*/
package tdtp3hg;

public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);
    }

    // le détachage existe seulement à partir de la prestation standard
    @Override
    public double detachage(double[][] tabTarifs) {
        return tabTarifs[2][colonne()];
    }

    // prix total : repassage toujours inclus
    // (on n'utilise plus super.nettoyage, car il est abstrait dans Prestation)
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs)
               + tabTarifs[3][colonne()];
    }
    
}

    