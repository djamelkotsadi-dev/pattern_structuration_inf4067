/* Leaf */
public class FichierTxt extends ElementFichier {
    public FichierTxt(String nom) { super(nom, "txt"); }

    @Override public void decrire() { decrire(0); }

    @Override protected void decrire(int niveau) {
        System.out.println("  ".repeat(niveau) + nom + " (" + type + ")");
    }
}
