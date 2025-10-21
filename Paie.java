public class Paie {
    public static void main(String[] args) {
        Employe[] employes = new Employe[5];
        employes[0] = new EmployeOrdinaire("Ali");
        ((EmployeOrdinaire) employes[0]).setInfosSalaire();

        employes[1] = new EmployeResponsable("Sami", 20, 45);
        employes[2] = new Commerciaux("Mohamed", 500, 20000);
        employes[3] = new Commerciaux("Leila", 450, 15000);
        employes[4] = new Commerciaux("Amine");
        ((Commerciaux) employes[4]).setInfosSalaire();

        System.out.println("\n----- Liste des salaires -----");
        for (int i = 0; i < employes.length; i++) {
            System.out.println(employes[i].getnom() + " gagne " + employes[i].getsalaire() + " D");
        }
    }
}
