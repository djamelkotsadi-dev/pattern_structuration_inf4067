/* Component : comportement commun a tous les elements */
public abstract class ElementFichier {
    protected String nom;
    protected String type;          // "txt", "pdf" ou "dossier"

    protected ElementFichier(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public String getNom()  { return nom; }
    public String getType() { return type; }

    /* affiche le nom et le type de l'element */
    public abstract void decrire();
    protected abstract void decrire(int niveau);
}
