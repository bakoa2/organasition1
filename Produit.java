package tp3;
public abstract class Produit {
    public abstract void methodeproduit();
}

class ProduitA extends Produit {
    @Override
    public void methodeproduit() {
        System.out.println("Je suis un produit de type A");
        System.out.println("produitA.methodeproduit()");
    }
}

class ProduitB extends Produit {
    @Override
    public void methodeproduit() {
        System.out.println("Je suis un produit de type B");
        System.out.println("produitB.methodeproduit()");
    }
}

class ProduitC extends Produit {
    @Override
    public void methodeproduit() {
        System.out.println("Je suis un produit de type C");
        System.out.println("produitC.methodeproduit()");
    }
}
