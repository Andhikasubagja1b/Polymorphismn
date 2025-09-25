package maatematika;

// Poin 4: MatematikaCanggih inherit dari class Matematika

import maatematika.matematika;

public class matematikacanggiih extends matematika {
    
    // Variabel untuk menyimpan NIM dan Nama
    private String nim;
    private String nama;

    // Poin 2: Buatlah konstruktor di class MatematikaCanggih dengan 2 parameter (NIM dan Nama)
    public matematikacanggiih(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        System.out.println("\nKonstruktor MatematikaCanggih dipanggil:");
        System.out.println("NIM: " + this.nim + ", Nama: " + this.nama);
    }
    
    // Poin 3: Lakukan overloading pada Method pertambahan
    // Overloading 1: Tambah 3 angka double
    public double pertambahan(double a, double b, double c) {
        System.out.println("MatematikaCanggih: Pertambahan 3 angka double (Overloading)");
        return a + b + c;
    }
    
    // Overloading 2: Tambah 2 angka double
    public double pertambahan(double a, double b) {
        System.out.println("MatematikaCanggih: Pertambahan 2 angka double (Overloading)");
        return a + b;
    }
    
    // Poin 3: Lakukan overloading pada Method pengurangan
    // Overloading: Kurang 3 angka integer
    public int pengurangan(int a, int b, int c) {
        System.out.println("MatematikaCanggih: Pengurangan 3 angka integer (Overloading)");
        return a - b - c;
    }
}