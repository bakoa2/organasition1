package tp3;   
public abstract class ProduitFactory {

    public Produit getProduit() {
        return createProduit();
    }

    protected abstract Produit createProduit();
}

class ProduitFactoryA extends ProduitFactory {
    @Override
    protected Produit createProduit() {
        return new ProduitA();
    }
}

class ProduitFactoryB extends ProduitFactory {
    @Override
    protected Produit createProduit() {
        return new ProduitB();
    }
}

class ProduitFactoryC extends ProduitFactory {
    @Override
    protected Produit createProduit() {
        return new ProduitC();
    }
}
