import java.util.ArrayList;
import java.util.List;

/* Composite : seul a gerer des fils (ajouter / supprimer / obtenir) */
public class Dossier extends ElementFichier {
    private final List<ElementFichier> elements = new ArrayList<>();

    public Dossier(String nom) { super(nom, "dossier"); }

    @Override public void decrire() { decrire(0); }

    @Override protected void decrire(int niveau) {
        // nom et type du dossier
        System.out.println("  ".repeat(niveau) + nom + " (" + type + ")");
        // puis delegation de la requete a chaque fils
        for (ElementFichier e : elements) {
            e.decrire(niveau + 1);
        }
    }

    public void ajouter(ElementFichier e)   { elements.add(e); }
    public void supprimer(ElementFichier e) { elements.remove(e); }
    public ElementFichier obtenir(int i)    { return elements.get(i); }
}
