package tdtp3hg;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class TDTP3HG {

    // saisit une date au format aaaa-mm-jj fautredemander tant que c'est invalide
    private static LocalDate lireDate(Scanner sc, String invite) {
        LocalDate d = null;
        while (d == null) {
            System.out.print(invite + " (aaaa-mm-jj) : ");
            try {
                d = LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Date invalide veuillez modifiez.");
            }
        }
        return d;
    }

    public static void main(String[] args) {
        double[][] tabTarifs = {{8, 12, 14}, {4, 4.20, 4.40}, {3, 4.50, 5.25}, {5, 5, 8}};
        Etablissement monEtab = new Etablissement("Pressing EPF", tabTarifs);

        // chargement : clients d'abord, puis dépôts
        monEtab.depuisFichierClients();
        monEtab.depuisFichierDepots();

        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            System.out.println();
            System.out.println("===== MENU =====");
            System.out.println("1 - Déposer des vêtements");
            System.out.println("2 - Récupérer des vêtements");
            System.out.println("3 - Lister les dépôts d'un jour");
            System.out.println("4 - Lister les dépôts d'un client sur une période");
            System.out.println("5 - Afficher l'établissement");
            System.out.println("0 - Quitter");
            System.out.print("Votre choix : ");
            try {
                choix = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choix = -1;
            }

            switch (choix) {
                case 1:
                    monEtab.deposer();
                    break;
                case 2:
                    monEtab.retirer();
                    break;
                case 3:
                    monEtab.lister(lireDate(sc, "Date"));
                    break;
                case 4:
                    System.out.print("Nom du client : ");
                    String nom = sc.nextLine();
                    System.out.print("Numéro de téléphone : ");
                    String tel = sc.nextLine();
                    LocalDate deb = lireDate(sc, "Date de début");
                    LocalDate fin = lireDate(sc, "Date de fin");
                    monEtab.lister(nom, tel, deb, fin);
                    break;
                case 5:
                    monEtab.afficher();
                    break;
                case 0:
                    System.out.println("Sauvegarde et fermeture...");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        // sauvegarde avant de quitter
        monEtab.versFichierClients();
        monEtab.versFichierDepots();
    }
}