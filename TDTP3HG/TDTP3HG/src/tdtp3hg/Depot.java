package tdtp3hg;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Depot {
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }

    public Client getClient() { return client; }
    public LocalDateTime getDateD() { return dateD; }
    public boolean estRecupere() { return dateR != null; }
    public void setDateR(LocalDateTime dateR) { this.dateR = dateR; }  


    public void retirer() {
        dateR = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
    }

    @Override
    public String toString() {
        String s = "Dépôt n°" + num + " | " + client + " | " + prest
                 + " | " + String.format("%.2f", prix) + " € | déposé le " + dateD;
        if (dateR != null) {
            s += " | récupéré le " + dateR;
        }
        return s;
    }


    public String versFichier() {
        String l1 = num + " : " + dateD;
        if (dateR != null) {
            l1 += " : " + dateR;
        }
        String l2 = client.getNom() + " : " + client.getTel();
        // Locale.US : force le point décimal (17.00) même sur un système en français
        String l3 = prest.versFichier() + " : " + String.format(Locale.US, "%.2f", prix);
        return l1 + System.lineSeparator() + l2 + System.lineSeparator() + l3;
    }
}