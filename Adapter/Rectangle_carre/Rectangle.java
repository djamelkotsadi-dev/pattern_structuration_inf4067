/* Classe existante qui manipule les rectangles (NON modifiee) */
public class Rectangle {
    private float longueur;
    private float largeur;

    public void setLong(float longueur) { this.longueur = longueur; }
    public void setLarg(float largeur)  { this.largeur = largeur; }

    public float perimetre() { return 2 * (longueur + largeur); }
    public float aire()      { return longueur * largeur; }
}
