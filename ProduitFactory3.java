public class ProduitFactory3 implements IProduitFactory {
   public ProduitFactory3() {
   }

   public ProduitA getProduitA() {
      return new ProduitA3();
   }

   public ProduitB getProduitB() {
      return new ProduitB3();
   }
}