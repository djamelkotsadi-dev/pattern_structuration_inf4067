import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Stack pile = new DListImpStack();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== PILE (DList adaptee en Stack) ===");
            System.out.println("1. push (empiler)");
            System.out.println("2. pop  (depiler)");
            System.out.println("3. top  (voir le sommet)");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            if (!sc.hasNextLine()) break;
            String choix = sc.nextLine().trim();

            switch (choix) {
                case "1":
                    System.out.print("Valeur a empiler : ");
                    if (!sc.hasNextLine()) return;
                    pile.push(sc.nextLine());
                    System.out.println("-> empile");
                    break;
                case "2": {
                    Object v = pile.pop();
                    System.out.println(v == null ? "-> pile vide" : "-> depile : " + v);
                    break;
                }
                case "3": {
                    Object v = pile.top();
                    System.out.println(v == null ? "-> pile vide" : "-> sommet : " + v);
                    break;
                }
                case "0":
                    System.out.println("Au revoir.");
                    return;
                default:
                    System.out.println("Choix invalide.");
            }
        }
    }
}
