import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    /* tous les dossiers crees (le numero 1 est la racine) */
    private static final List<Dossier> dossiers = new ArrayList<>();

    /* lit un entier, retourne -1 si la saisie n'est pas un nombre */
    private static int lireEntier(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /* demande dans quel dossier agir (pas de question s'il n'y a que la racine) */
    private static Dossier choisirDossier(Scanner sc) {
        if (dossiers.size() == 1) return dossiers.get(0);
        System.out.println("Dans quel dossier ?");
        for (int i = 0; i < dossiers.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + dossiers.get(i).getNom());
        }
        System.out.print("Numero : ");
        int n = lireEntier(sc);
        if (n < 1 || n > dossiers.size()) {
            System.out.println("-> numero invalide");
            return null;
        }
        return dossiers.get(n - 1);
    }

    private static void ajouter(Scanner sc, String genre) {
        System.out.print("Nom du " + genre + " : ");
        String nom = sc.nextLine().trim();
        if (nom.isEmpty()) {
            System.out.println("-> nom vide");
            return;
        }
        Dossier parent = choisirDossier(sc);
        if (parent == null) return;

        ElementFichier e;
        if (genre.equals("dossier")) {
            Dossier d = new Dossier(nom);
            dossiers.add(d);
            e = d;
        } else if (genre.equals("fichier TXT")) {
            e = new FichierTxt(nom);
        } else {
            e = new FichierPdf(nom);
        }
        parent.ajouter(e);
        System.out.println("-> '" + nom + "' ajoute dans '" + parent.getNom() + "'");
    }

    private static void supprimer(Scanner sc) {
        Dossier parent = choisirDossier(sc);
        if (parent == null) return;

        /* liste le contenu direct du dossier : obtenir(i) jusqu'a la fin */
        List<ElementFichier> contenu = new ArrayList<>();
        try {
            for (int i = 0; ; i++) contenu.add(parent.obtenir(i));
        } catch (IndexOutOfBoundsException fin) {
            // fin du contenu
        }
        if (contenu.isEmpty()) {
            System.out.println("-> le dossier '" + parent.getNom() + "' est vide");
            return;
        }
        for (int i = 0; i < contenu.size(); i++) {
            ElementFichier e = contenu.get(i);
            System.out.println("  " + (i + 1) + ". " + e.getNom() + " (" + e.getType() + ")");
        }
        System.out.print("Numero du fichier a supprimer : ");
        int n = lireEntier(sc);
        if (n < 1 || n > contenu.size()) {
            System.out.println("-> numero invalide");
            return;
        }
        ElementFichier cible = contenu.get(n - 1);
        if (cible instanceof Dossier) {
            System.out.println("-> suppression de dossiers non proposee ici (fichiers seulement)");
            return;
        }
        parent.supprimer(cible);
        System.out.println("-> '" + cible.getNom() + "' supprime");
    }

    public static void main(String[] args) {
        Dossier racine = new Dossier("racine");
        dossiers.add(racine);

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== SYSTEME DE FICHIERS ===");
                System.out.println("1. Ajouter un dossier");
                System.out.println("2. Ajouter un fichier TXT");
                System.out.println("3. Ajouter un fichier PDF");
                System.out.println("4. Afficher l'arborescence");
                System.out.println("5. Supprimer un fichier");
                System.out.println("0. Quitter");
                System.out.print("Choix : ");
                if (!sc.hasNextLine()) break;
                String choix = sc.nextLine().trim();

                switch (choix) {
                    case "1": ajouter(sc, "dossier");     break;
                    case "2": ajouter(sc, "fichier TXT"); break;
                    case "3": ajouter(sc, "fichier PDF"); break;
                    case "4": racine.decrire();           break;
                    case "5": supprimer(sc);              break;
                    case "0":
                        System.out.println("Au revoir.");
                        return;
                    default:
                        System.out.println("Choix invalide.");
                }
            }
        }
    }
}