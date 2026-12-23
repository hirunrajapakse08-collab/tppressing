package tdtp3hg;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Etablissement {
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private Scanner sc = new Scanner(System.in);   
    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 1000;
    private static final String FICH_CLIENTS = "FichierClients.txt";
    private static final String FICH_DEPOTS = "FichierDepots.txt";

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
        this.nbreClients = 0;
        this.nbreDepots = 0;
    }

    public void afficher() {
        System.out.println("Établissement : " + nom);
        System.out.println("Clients (" + nbreClients + ") :");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println("  " + tabClients[i]);
        }
        System.out.println("Dépôts (" + nbreDepots + ") :");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println("  " + tabDepots[i]);
        }
    }

    // Clients 
    public Client ajouter(String nom, String tel) {
        return inserer(new Client(nom, tel));
    }

    public Client ajouter(String nom, String tel, String email) {
        return inserer(new Client(nom, tel, email));
    }

    private Client inserer(Client c) {
        Client existant = rechercher(c.getNom(), c.getTel());
        if (existant != null) {
            return existant;
        }
        if (nbreClients >= MAX_CLIENTS) {
            return null;
        }
        int i = nbreClients;
        while (i > 0 && tabClients[i - 1].placerApres(c)) {
            tabClients[i] = tabClients[i - 1];
            i--;
        }
        tabClients[i] = c;
        nbreClients++;
        return c;
    }

    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

    // Dépôts
    public double ajouter(Client client, char categorie, boolean repassage) {
        return enregistrer(client, new PrestationExpress(categorie, repassage));
    }

    public double ajouter(Client client, char categorie) {
        return enregistrer(client, new PrestationStandard(categorie));
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        return enregistrer(client, new PrestationIntensive(categorie, typeTache));
    }

    private double enregistrer(Client client, Prestation prest) {
        if (nbreDepots >= MAX_DEPOTS) {
            return -1;
        }
        double prix = prest.nettoyage(tabTarifs);
        LocalDateTime maintenant = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, prest, prix, maintenant);
        nbreDepots++;
        return prix;
    }

    // Saisies (utilitaires)
    private int lireEntier(int min, int max) {
        int n = min - 1;
        while (n < min || n > max) {
            System.out.print("Votre choix (" + min + " à " + max + ") : ");
            try {
                n = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                n = min - 1;
            }
        }
        return n;
    }

    private char lireCategorie() {
        String s = "";
        while (!(s.equals("A") || s.equals("B") || s.equals("C"))) {
            System.out.print("Catégorie du vêtement (A, B ou C) : ");
            s = sc.nextLine().trim().toUpperCase();
        }
        return s.charAt(0);
    }

    //Déposer / Retirer
    public void deposer() {
        System.out.print("Nom du client : ");
        String nomC = sc.nextLine();
        System.out.print("Numéro de téléphone : ");
        String tel = sc.nextLine();

        Client c = rechercher(nomC, tel);
        if (c == null) {                       // nouveau client
            System.out.print("Nouveau client. Email (vide si aucun) : ");
            String email = sc.nextLine();
            if (email.isEmpty()) {
                c = ajouter(nomC, tel);
            } else {
                c = ajouter(nomC, tel, email);
            }
        }
        if (c == null) {
            System.out.println("Impossible d'ajouter le client (tableau plein).");
            return;
        }

        int choix;
        do {
            System.out.println("Prestation : 1 = express, 2 = standard, 3 = intensive, 0 = terminer");
            choix = lireEntier(0, 3);
            if (choix != 0) {
                char cat = lireCategorie();
                double prix;
                if (choix == 1) {
                    System.out.print("Repassage (o/n) ? ");
                    boolean rep = sc.nextLine().trim().equalsIgnoreCase("o");
                    prix = ajouter(c, cat, rep);
                } else if (choix == 2) {
                    prix = ajouter(c, cat);
                } else {
                    System.out.println("Type de tache : 1 = sueur, 2 = vin, 3 = graisse, 4 = encre");
                    int tache = lireEntier(1, 4);
                    prix = ajouter(c, cat, tache);
                }
                if (prix < 0) {
                    System.out.println("Tableau des dépôts plein.");
                } else {
                    System.out.printf("Prix de la prestation : %.2f €%n", prix);
                }
            }
        } while (choix != 0);
    }

    public void retirer() {
        System.out.print("Nom du client : ");
        String nomC = sc.nextLine();
        System.out.print("Numéro de téléphone : ");
        String tel = sc.nextLine();

        Client c = rechercher(nomC, tel);
        if (c == null) {
            System.out.println("Client inconnu.");
            return;
        }
        // 1) afficher ce que le client doit récupérer
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d.getClient() == c && !d.estRecupere()) {
                System.out.println(d);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun vêtement à récupérer.");
            return;
        }
        // 2) enregistrer la récupération
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d.getClient() == c && !d.estRecupere()) {
                d.retirer();
            }
        }
        System.out.println(nb + " vêtement(s) récupéré(s).");
    }

    // Lister
    public void lister(LocalDate dateD) {
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            if (d.getDateD().toLocalDate().equals(dateD)) {
                System.out.println(d);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun dépôt le " + dateD + ".");
        }
    }

    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            Depot d = tabDepots[i];
            LocalDate jour = d.getDateD().toLocalDate();
            boolean memeClient = d.getClient().getNom().equals(nom)
                              && d.getClient().getTel().equals(tel);
            boolean dansPeriode = !jour.isBefore(dateDeb) && !jour.isAfter(dateFin);
            if (memeClient && dansPeriode) {
                System.out.println(d);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun dépôt pour ce client entre le " + dateDeb + " et le " + dateFin + ".");
        }
    }

    // ---------- Fichier des clients ----------
    public void versFichierClients() {
        try {
            FileWriter fich = new FileWriter(FICH_CLIENTS);
            for (int i = 0; i < nbreClients; i++) {
                fich.write(tabClients[i].versFichier() + System.lineSeparator());
            }
            fich.close();
        } catch (IOException e) {
            System.out.println("Erreur d'écriture du fichier clients : " + e.getMessage());
        }
    }

    public void depuisFichierClients() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FICH_CLIENTS));
            String ligne = br.readLine();
            while (ligne != null) {
                String[] tab = ligne.split(" : ");
                if (tab.length == 2) {
                    ajouter(tab[0], tab[1]);
                } else {
                    ajouter(tab[0], tab[1], tab[2]);
                }
                ligne = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException e) {
            // premier lancement : pas encore de fichier, ce n'est pas une erreur
        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier clients : " + e.getMessage());
        }
    }

    // Fichier des dépôts
    public void versFichierDepots() {
        try {
            FileWriter fich = new FileWriter(FICH_DEPOTS);
            for (int i = 0; i < nbreDepots; i++) {
                fich.write(tabDepots[i].versFichier() + System.lineSeparator());
            }
            fich.close();
        } catch (IOException e) {
            System.out.println("Erreur d'écriture du fichier dépôts : " + e.getMessage());
        }
    }

    // à appeler APRÈS depuisFichierClients (on retrouve les clients par rechercher)
    public void depuisFichierDepots() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FICH_DEPOTS));
            String ligne = br.readLine();
            while (ligne != null) {
                // ligne 1 : numéro, date de dépôt, (date de récupération)
                String[] t1 = ligne.split(" : ");
                int num = Integer.parseInt(t1[0]);
                LocalDateTime dateD = LocalDateTime.parse(t1[1]);
                // ligne 2 : nom, téléphone
                String[] t2 = br.readLine().split(" : ");
                Client client = rechercher(t2[0], t2[1]);
                // ligne 3 : catégorie, (repassage ou tache), prix
                String[] t3 = br.readLine().split(" : ");
                char cat = t3[0].charAt(0);
                double prix = Double.parseDouble(t3[t3.length - 1]);
                Prestation prest;
                if (t3.length == 2) {
                    prest = new PrestationStandard(cat);
                } else if (t3[1].equals("true") || t3[1].equals("false")) {
                    prest = new PrestationExpress(cat, Boolean.parseBoolean(t3[1]));
                } else {
                    prest = new PrestationIntensive(cat, Integer.parseInt(t3[1]));
                }
                Depot d = new Depot(num, client, prest, prix, dateD);
                if (t1.length == 3) {
                    d.setDateR(LocalDateTime.parse(t1[2]));
                }
                tabDepots[nbreDepots] = d;
                nbreDepots++;
                ligne = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException e) {
            // premier lancement
        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier dépôts : " + e.getMessage());
        }
    }
}