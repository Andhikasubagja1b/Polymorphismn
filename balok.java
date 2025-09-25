// File: Balok.java (di package bangunruang)
package bangunruang;

import bangundatar.persegipanjang;

public class balok extends persegipanjang {
    private double tinggi;

    public balok(double panjang, double lebar, double tinggi) {
        super(panjang, lebar);
        this.tinggi = tinggi;
    }
    
    public double luasPermukaan() {
        // Menggunakan variabel protected dari kelas induk
        return 2 * (super.luas() + (this.panjang * this.tinggi) + (this.lebar * this.tinggi));
    }
    
    public double volume() {
        return super.luas() * this.tinggi;
    }
}
