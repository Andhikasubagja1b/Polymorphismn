package maatematika;

// Poin 1: Buatlah class MatematikaBeraksi

import maatematika.matematikacanggiih;

public class matematikaberaksi {
    
    // Poin 5: Uji di kelas MatematikaBeraksi dengan parameter pecahan: 12.5, 28.7, 14.2
    public void ujiMatematika(double a, double b, double c) {
        
        // Membuat objek MatematikaCanggih untuk menguji inheritance dan constructor
        // Ganti dengan NIM dan Nama Anda
        matematikacanggiih mc = new matematikacanggiih("2023001", "Budi Santoso"); 

        System.out.println("\n--- Pengujian Method Overloading (Poin 3) ---");
        
        // Menguji Overloading pertambahan 3 angka double
        double hasilTambahTiga = mc.pertambahan(a, b, c);
        System.out.println("pertambahan(" + a + ", " + b + ", " + c + ") = " + hasilTambahTiga); // Contoh: pertambahan(12.5, 28.7, 14.2)

        // Menguji Overloading pertambahan 2 angka double
        double hasilTambahDua = mc.pertambahan(23.0, 34.5);
        System.out.println("pertambahan(23.0, 34.5) = " + hasilTambahDua); // Contoh: pertambahan(23, 34.5)
        
        // Menguji Overloading pengurangan 3 angka integer
        int hasilKurangTiga = mc.pengurangan(50, 10, 5);
        System.out.println("pengurangan(50, 10, 5) = " + hasilKurangTiga);
        
        System.out.println("\n--- Pengujian Method Inheritance (Poin 4) ---");
        
        // Menguji method perkalian yang di-inherit dari Matematika (Poin 4)
        int hasilKali = mc.perkalian(5, 4);
        System.out.println("perkalian(5, 4) = " + hasilKali);
        
        // Menguji method pembagian yang di-inherit dari Matematika (Poin 4)
        double hasilBagi = mc.pembagian(100.0, 3.0);
        System.out.println("pembagian(100.0, 3.0) = " + hasilBagi);
    }
}