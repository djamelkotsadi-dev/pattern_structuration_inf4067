/* Adaptateur : un carre est un rectangle dont longueur = largeur = cote */
public class AdaptRectangle implements ICarre {
    private final Rectangle rectangle = new Rectangle();

    public void setCote(float cote) {
        rectangle.setLong(cote);
        rectangle.setLarg(cote);
    }

    public float perimetre() { return rectangle.perimetre(); }
    public float aire()      { return rectangle.aire(); }
}
