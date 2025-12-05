package construction.singleton;

public final class Singleton {

    private static Singleton instance = null;

    public int x;
    public int y;

    // Constructeur privé sans paramètres
    private Singleton() {
        this.x = 0;
        this.y = 0;
    }

    // Constructeur privé avec paramètres
    private Singleton(int x2, int y2) {
        this.x = x2;
        this.y = y2;
    }

    // Méthode Singleton classique
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    // Surcharge avec paramètres
    public static Singleton getInstance(int x, int y) {
        if (instance == null) {
            instance = new Singleton(x, y);
        }
        return instance;
    }

    public int Somme(int x, int y) {
        return x + y;
    }

    public float moyenne(int x, int y) {
        return Somme(x, y) / 2;
    }

    public void affiche() {
        System.out.println("\nJe suis une instance et mes valeurs sont : x = " + this.x + " et y = " + this.y);
    }

    // Empêcher le clonage
    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }
}
