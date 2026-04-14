// Superclass
class Hewan {
    public void suara() {
        System.out.println("Hewan bersuara...");
    }

    public void info() {
        System.out.println("Saya adalah hewan");
    }
}

// Subclass Anjing
class Anjing extends Hewan {
    @Override
    public void suara() {
        System.out.println("Guk guk!");
    }
}

// Subclass Kucing
class Kucing extends Hewan {
    @Override
    public void suara() {
        System.out.println("Meong!");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Hewan h = new Hewan();
        Anjing a = new Anjing();
        Kucing k = new Kucing();

        h.suara();   // → Hewan bersuara...
        a.suara();   // → Guk guk!
        k.suara();   // → Meong!

        // Method info() tidak di-override, tetap diwarisi
        a.info();    // → Saya adalah hewan
        k.info();    // → Saya adalah hewan

        // Polimorfisme: referensi Hewan, objek Anjing
        Hewan polimorf = new Anjing();
        polimorf.suara(); // → Guk guk!
    }
}