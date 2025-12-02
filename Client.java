package tp3;
public class Client {

    public static void main(String[] args) {

        System.out.println(".......... Méthode 2 : Factory Method ............");

        ProduitFactory produitfactoryA = new ProduitFactoryA();
        ProduitFactory produitfactoryB = new ProduitFactoryB();
        ProduitFactory produitfactoryC = new ProduitFactoryC();

        Produit produit;

        // Produit de type A
        produit = produitfactoryA.getProduit();
        produit.methodeproduit();

        // Produit de type B
        produit = produitfactoryB.getProduit();
        produit.methodeproduit();

        // Produit de type C
        produit = produitfactoryC.getProduit();
        produit.methodeproduit();
    }
}
