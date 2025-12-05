package construction.singleton;

public class TestSingleton {

    public static void main(String[] args) {

        int som = Singleton.getInstance().Somme(2, 5);
        System.out.println("La somme est : " + som);

        // Première instance créée (8,3)
        Singleton s1 = Singleton.getInstance(8, 3);
        s1.affiche();

        // Deuxième tentative de création -> les valeurs ne changent pas (Singleton)
        Singleton s2 = Singleton.getInstance(16, 19);
        s2.affiche();
    }
}
