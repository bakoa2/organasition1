public class Personne extends Famille {

    Personne(String nom){
        this.nom=nom;
        
    }

    public String getNom(){
        return nom;
    };

    @Override
    public void afficher() {
         System.out.println("nom de la personne est "+nom);
        
    }

   
   

   

   
}
