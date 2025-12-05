package tp2;
public class FabriqueProduit {

    public static final String TYPE_A = "A";
    public static final String TYPE_B = "B";
    public static final String TYPE_C = "C";

    public Produit createProduit(String typeString) {
        Produit produit = null;

        switch (typeString) {
            case TYPE_A:
                produit = new ProduitA();
                break;

            case TYPE_B:
                produit = new ProduitB();
                break;

            case TYPE_C:
                produit = new ProduitC();
                break;
            case TYPE_D:
                produit = new ProduitD();
                break;
            

            default:
                throw new IllegalArgumentException("Type de produit inconnu : " + typeString);
        }

        return produit;
    }
}