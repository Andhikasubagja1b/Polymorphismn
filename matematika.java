package maatematika;

// Poin 1: Buatlah class Matematika
public class matematika {
    
    // Method dasar untuk pertambahan (dua angka integer)
    public int pertambahan(int a, int b) {
        System.out.println("Matematika: Pertambahan integer");
        return a + b;
    }

    // Method dasar untuk pengurangan (dua angka integer)
    public int pengurangan(int a, int b) {
        System.out.println("Matematika: Pengurangan integer");
        return a - b;
    }

    // Method dasar untuk perkalian (dua angka integer) - untuk digunakan di MatematikaCanggih
    public int perkalian(int a, int b) {
        System.out.println("Matematika: Perkalian integer");
        return a * b;
    }
    
    // Method dasar untuk pembagian (dua angka double, agar hasilnya akurat)
    public double pembagian(double a, double b) {
        System.out.println("Matematika: Pembagian double");
        return a / b;
    }

    // Method dasar untuk modulus
    public int modulus(int a, int b) {
        System.out.println("Matematika: Modulus integer");
        return a % b;
    }
}