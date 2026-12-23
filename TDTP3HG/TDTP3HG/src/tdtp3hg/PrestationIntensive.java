/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tdtp3hg;

public class PrestationIntensive extends PrestationStandard {
    private int typeTache; // 1 sueur 2 vin 3 graisse 4 encre
    private static final double[] MAJORATIONS = {0.10, 0.20, 0.30, 0.40};

    public PrestationIntensive(char categorie, int typeTache) {
        super(categorie);
        this.typeTache = typeTache;
    }

    @Override
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }

    @Override
    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }

    // nettoyage() est hérité de PrestationStandard : il appellera


    @Override   
    public String toString() {
        return super.toString() + ", tache : " + typeTache;
    }
public String versFichier() {
    return getCategorie() + " : " + typeTache;
}
}