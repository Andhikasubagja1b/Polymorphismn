package maatematika;

public class matematikamain {
    public static void main(String[] args) {
        
        System.out.println("===== Latihan Overloading dan Inheritance =====");

        // Membuat objek MatematikaBeraksi
        matematikaberaksi aksi = new matematikaberaksi();
        
        // Poin 5 & 6: Menjalankan pengujian sesuai soal
        aksi.ujiMatematika(12.5, 28.7, 14.2);
        
        System.out.println("\n===== Contoh Tambahan (Poin 6) =====");
        
        // Membuat objek MatematikaCanggih baru untuk contoh tambahan
        matematikacanggiih mc2 = new matematikacanggiih("2023002", "Diah Ayu");
        
        // Contoh: pertambahan(12.6, 28, 14) -> Akan memanggil method pertambahan(double, double) 
        // setelah 12.6+28.0 (40.6) ditambahkan 14.0, atau bisa juga 
        // kita asumsikan pemanggilan method yang memiliki 3 parameter seperti soal:
        double hasil1 = mc2.pertambahan(12.6, 28.0, 14.0); // 28 dan 14 akan dikonversi ke double
        System.out.println("pertambahan(12.6, 28, 14) = " + hasil1); 
        
        // Contoh: pertambahan(3.4, 9) -> Akan memanggil method pertambahan(double, double)
        double hasil2 = mc2.pertambahan(3.4, 9.0); // 9 akan dikonversi ke double
        System.out.println("pertambahan(3.4, 9) = " + hasil2);
    }
}