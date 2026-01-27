import java.util.ArrayList;
import java.util.List;

public class  GroupeFamille extends Famille {
    private String NomPere;
     private String NomMere;
    private List<Famille> membres = new ArrayList<>();

   GroupeFamille(Famille Pere, Famille Mere){
        this.NomPere= Pere.getNom();
        this.NomMere =Mere.getNom();
    }
    public String getNom(){
        return "Famille:"+NomPere;
    };

    public void afficher() {
        System.out.println("Famille de "+NomPere+" et "+NomMere);

        for(Famille membre : membres){
            membre.afficher();
        }
       
    }

  
    public void ajouter(Famille membre) {
        membres.add(membre);
        
        
    }
    public void supprimer(Famille membre) {
         membres.remove(membre);
    }


public Famille rechercher(String nom) {

    for (Famille membre : membres) {

        // si c'est une personne
        if (membre instanceof Personne) {
            if (membre.getNom().equalsIgnoreCase(nom)) {
                return membre;
            }
        }

        // si c'est un groupe
        if (membre instanceof GroupeFamille) {
            Famille resultat =
                    ((GroupeFamille) membre).rechercher(nom);
            if (resultat != null) {
                return resultat;
            }
        }
    }
    return null;
}

}

