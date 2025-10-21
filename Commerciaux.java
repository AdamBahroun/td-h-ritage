import java.util.Scanner;

public class Commerciaux extends Employe {
    private double fixe;
    private double chiffre_affaires;

    public Commerciaux(String nom) {
        super(nom);
    }

    public Commerciaux(String nom, double fixe, double chiffre_affaires) {
        super(nom);
        this.fixe = fixe;
        this.chiffre_affaires = chiffre_affaires;
    }

    public void setInfosSalaire() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le salaire fixe pour " + nom + " : ");
        fixe = sc.nextDouble();
        System.out.print("Entrez le chiffre d'affaires réalisé : ");
        chiffre_affaires = sc.nextDouble();
    }

    public double getsalaire() {
        return fixe + (chiffre_affaires * 0.01);
    }
}
