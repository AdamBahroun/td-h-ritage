import java.util.Scanner;

public class EmployeOrdinaire extends Employe {
    protected double th;
    protected double heures;

    public EmployeOrdinaire(String nom) {
        super(nom);
    }

    public EmployeOrdinaire(String nom, double th, double heures) {
        super(nom);
        this.th = th;
        this.heures = heures;
    }
    public void setInfosSalaire() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le tarif horaire pour " + nom + " : ");
        th = sc.nextDouble();
        System.out.print("Entrez le nombre d'heures travaillées : ");
        heures = sc.nextDouble();
    }
    public double getsalaire() {
        if (heures <= 39) {
            return heures * th;
        } else {
            double supp = heures - 39;
            return (39 * th) + (supp * th * 1.3);
        }
        
    }
}
