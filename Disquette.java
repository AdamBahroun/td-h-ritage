public class Disquette extends Mere{
    public Disquette(String nom,Double taille,int secteur,int piste){
    super(nom,taille,secteur,piste);}
    public double getEspaceDisque(){
    return piste*secteur*taille;
   }
   public double getEspaceLibre(){
    int s=0;
    if (fich.length>0) {
        for (int i = 0; i < fich.length; i++) {
        s+=fich[i].gettaille();
    }
    return getEspaceDisque()-s; 
   }
    else{
        return getEspaceDisque();
    }}
    
}