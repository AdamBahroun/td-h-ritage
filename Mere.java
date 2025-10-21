public class Mere {
    protected String nom;
    protected double taille;
    protected int secteur;
    protected int piste;
    protected Fichier[] fich;
    protected int nbFichiers;

    public Mere(String nom, Double taille, int secteur, int piste) {
        this.fich = new Fichier[50];
        this.nom = nom;
        this.taille = taille;
        this.secteur = secteur;
        this.piste = piste;
        this.nbFichiers = 0;
    }

    public void ajouterFichier(Fichier f) {
        if (getEspaceLibre() >= f.gettaille()) {
            if (nbFichiers < fich.length) {
                fich[nbFichiers] = f;
                nbFichiers++;
                System.out.println("Fichier ajouté : " + f.getnom());
            } else {
                System.out.println("Espace de stockage plein (tableau saturé)");
            }
        } else {
            System.out.println("Espace insuffisant pour le fichier " + f.getnom());
        }
    }

    public void explorerExtension(String ext) {
        System.out.println("Fichiers avec extension '" + ext + "' :");
        boolean trouve = false;
        for (int i = 0; i < nbFichiers; i++) {
            if (fich[i].getextension().equals(ext)) {
                System.out.println("- " + fich[i].getnom() + " | " +
                        fich[i].getextension() + " | " +
                        fich[i].getemplacement() + " | " +
                        fich[i].gettaille() + " ko");
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun fichier trouvé avec cette extension.");
        }
    }

    public double getEspaceLibre() {
        double s = 0;
        for (int i = 0; i < nbFichiers; i++) {
            s += fich[i].gettaille();
        }
        return getEspaceDisque() - s;
    }

    public double getEspaceDisque() {
        return 0; 
    }
}
