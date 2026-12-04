import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ICarre carre = new AdaptRectangle();
        Scanner sc = new Scanner(System.in);
        boolean coteDefini = false;

        while (true) {
            System.out.println("\n=== CARRE (Rectangle adapte en ICarre) ===");
            System.out.println("1. Definir le cote");
            System.out.println("2. Calculer le perimetre");
            System.out.println("3. Calculer l'aire");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            if (!sc.hasNextLine()) break;
            String choix = sc.nextLine().trim();

            switch (choix) {
                case "1":
                    System.out.print("Cote : ");
                    if (!sc.hasNextLine()) return;
                    try {
                        float cote = Float.parseFloat(sc.nextLine().trim().replace(',', '.'));
                        if (cote < 0) {
                            System.out.println("-> le cote doit etre positif");
                        } else {
                            carre.setCote(cote);
                            coteDefini = true;
                            System.out.println("-> cote = " + cote);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("-> nombre invalide");
                    }
                    break;
                case "2":
                    System.out.println(coteDefini ? "-> perimetre = " + carre.perimetre()
                                                  : "-> definissez d'abord le cote (choix 1)");
                    break;
                case "3":
                    System.out.println(coteDefini ? "-> aire = " + carre.aire()
                                                  : "-> definissez d'abord le cote (choix 1)");
                    break;
                case "0":
                    System.out.println("Au revoir.");
                    return;
                default:
                    System.out.println("Choix invalide.");
            }
        }
    }
}
