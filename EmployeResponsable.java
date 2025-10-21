public class EmployeResponsable extends EmployeOrdinaire {

    public EmployeResponsable(String nom) {
        super(nom);
    }

    public EmployeResponsable(String nom, double th, double heures) {
        super(nom, th, heures);
    }

    public double getsalaire() {
        if (heures <= 39) {
            return heures * th;
        } else {
            double supp = heures - 39;
            return (39 * th) + (supp * th * 1.5);
        }
    }
}
