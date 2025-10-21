public class Fichier {
    private String nom;
    private String extension;
    private String emplacement;
    private double taille;
    public Fichier( String nom,String extension,String emplacement,double taille ){
        this.nom=nom;
        this.extension=extension;
        this.emplacement=emplacement;
        this.taille=taille;    }
    public String getnom(){
        return nom;
    } 
    public String getextension(){
        return extension;
    } 
    public String getemplacement(){
        return emplacement;
    } 
    public double gettaille(){
        return taille;
    } 
    public void setnom(String x){
        nom=x;
    } 
    public void setextension(String x){
        extension=x;
    } 
    public void setemplacement(String x){
        emplacement=x;
    } 
    public void settaille(double x){
        taille=x;
    } 

}