/* Leaf */
public class FichierPdf extends ElementFichier {
    public FichierPdf(String nom) { super(nom, "pdf"); }

    @Override public void decrire() { decrire(0); }

    @Override protected void decrire(int niveau) {
        System.out.println("  ".repeat(niveau) + nom + " (" + type + ")");
    }
}
