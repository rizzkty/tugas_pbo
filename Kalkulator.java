public class Kalkulator {

    // Overload 1: dua int
    public int tambah(int a, int b) {
        return a + b;
    }

    // Overload 2: dua double
    public double tambah(double a, double b) {
        return a + b;
    }

    // Overload 3: tiga int
    public int tambah(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Kalkulator k = new Kalkulator();

        System.out.println(k.tambah(5, 3));          // → 8
        System.out.println(k.tambah(2.5, 1.5));      // → 4.0
        System.out.println(k.tambah(1, 2, 3));        // → 6
    }
}