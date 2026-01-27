import java.util.Scanner;

public class Client {

    public static void main(String[] args){

        Famille pere = new Personne("Bakoa eugene");
        Famille mere = new Personne("Ngo boum chantale");

        Famille enfant1 = new Personne("Bakoa franck");
        Famille enfant2 = new Personne("Boum samuel");
         Famille enfant3 = new Personne("Bakoa theresa");
        Famille enfant4= new Personne("Bakoa martine melody");
         Famille enfant5= new Personne("boum Bakoa samuel steve");

        Famille grandperep = new Personne("nzon");
        Famille grandmerep= new Personne("Ndjogo theresa");





       


        Famille famille1 = new GroupeFamille(pere,mere);
        // afficher les membres de la familles pour la 1er fois
        
         System.out.println(famille1.getNom()); 
        //ajouter un enfant

      ((GroupeFamille) famille1).ajouter(enfant1);
       ((GroupeFamille) famille1).ajouter(enfant2);
       ((GroupeFamille) famille1).ajouter(enfant3);
       ((GroupeFamille) famille1).ajouter(enfant4);
        ((GroupeFamille) famille1).ajouter(enfant5);
        famille1.afficher();

         Famille famille2 = new GroupeFamille(grandperep,grandmerep);

         ((GroupeFamille) famille2).ajouter(pere);

         famille2.afficher();


        Scanner sc = new Scanner(System.in);


        int choix;

        do {
             famille2.afficher();

            System.out.println("\n1. Ajouter");
            System.out.println("2. Supprimer");
            System.out.println("3. Rechercher");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

                  choix = sc.nextInt();
            sc.nextLine(); // vider le buffer

            switch (choix) {

                case 1: // AJOUTER
                    System.out.print("Nom du nouveau membre : ");
                    String nomAjout = sc.nextLine();

                    ((GroupeFamille) famille2).ajouter(new Personne(nomAjout));
                    System.out.println(" Membre ajouté avec succès : " + nomAjout);
                    break;

                case 2: // SUPPRIMER
                    System.out.print("Nom du membre à supprimer : ");
                    String nomSuppr = sc.nextLine();

                    Famille membreSuppr = ((GroupeFamille) famille1).rechercher(nomSuppr);
                    if (membreSuppr != null) {
                       ((GroupeFamille) famille2).supprimer(membreSuppr);
                        System.out.println(" Membre supprimé avec succès : " + nomSuppr);
                    } else {
                        System.out.println(" Échec : membre introuvable.");
                    }
                    break;

                case 3: // RECHERCHER
                    System.out.print("Nom du membre à rechercher : ");
                    String nomRecherche = sc.nextLine();

                    Famille resultat = ((GroupeFamille) famille2).rechercher(nomRecherche);
                    if (resultat != null) {
                        System.out.println("Succès : le membre \"" + nomRecherche + "\" existe.");
                    } else {
                        System.out.println(" Échec : aucun membre nommé \"" + nomRecherche + "\".");
                    }
                    break;

                case 4: // AFFICHER
                    System.out.println("\n Arbre généalogique :");
                    ((GroupeFamille) famille2).afficher();
                    break;

                case 0:
                    System.out.println(" Programme terminé.");
                    break;

                default:
                    System.out.println(" Choix invalide. Réessayez.");
            }

        } while (choix != 0);

        sc.close();

    }
}