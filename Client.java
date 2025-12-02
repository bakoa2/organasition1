package tp2;
public class Client {
    public static void main(String[] args) {

        System.out.println("Bonjour tout le monde !");

        FabriqueProduit fabriqueProduit = new FabriqueProduit();
        Produit produit;

        // Produit A
        produit = fabriqueProduit.createProduit(FabriqueProduit.TYPE_A);
        produit.methodeProduit();

        // Produit B
        produit = fabriqueProduit.createProduit(FabriqueProduit.TYPE_B);
        produit.methodeProduit();

        // Produit C
        produit = fabriqueProduit.createProduit(FabriqueProduit.TYPE_C);
        produit.methodeProduit();

        // Type inconnu → Exception volontaire
        String d = "D";
        try {
            produit = fabriqueProduit.createProduit(d);
            produit.methodeProduit();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}