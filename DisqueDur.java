public class DisqueDur extends Mere {
    private int nbrsurface;

    public DisqueDur(String nom, Double taille, int secteur, int piste, int nbrsurface) {
        super(nom, taille, secteur, piste);
        this.nbrsurface = nbrsurface;
    }

    public double getEspaceDisque() {
        return nbrsurface * piste * secteur * taille;
    }
}
