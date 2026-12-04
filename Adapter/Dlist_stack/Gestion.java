/* Client : sait manipuler les piles (interface Stack) */
public class Gestion {
    private final Stack pile;

    public Gestion(Stack pile) { this.pile = pile; }

    public void test() {
        pile.push("A");
        pile.push("B");
        pile.push("C");
        System.out.println("top = " + pile.top());   // C
        System.out.println("pop = " + pile.pop());   // C
        System.out.println("pop = " + pile.pop());   // B
        System.out.println("top = " + pile.top());   // A
    }
}
