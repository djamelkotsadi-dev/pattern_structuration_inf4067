/* Client : ne connait que l'interface ICarre */
public class Programme {
    private final ICarre iCarre;

    public Programme(ICarre iCarre) { this.iCarre = iCarre; }

    public void executer() {
        iCarre.setCote(5);
        System.out.println("Perimetre = " + iCarre.perimetre());   // 20.0
        System.out.println("Aire      = " + iCarre.aire());        // 25.0
    }
}
