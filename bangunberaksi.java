// File: bangunberaksi.java (di package bangunberaksi)
package bangunberaksi;

import bangundatar.persegi;
import bangundatar.persegipanjang;
import bangundatar.Lingkaran;
import bangundatar.segitiga;
import bangunruang.kubus;
import bangunruang.balok;
import bangunruang.prisma;
import bangunruang.Tabung;

public class bangunberaksi {
    public static void main(String[] args) {
        // Uji Coba Bangun Datar
        persegi persegi = new persegi(5);
        persegipanjang pp = new persegipanjang(10, 5);
        Lingkaran lingkaran = new Lingkaran(7);
        segitiga segitiga = new segitiga(6, 8, 10, 8, 6);

        System.out.println("Luas Persegi: " + persegi.luas());
        System.out.println("Keliling Persegi Panjang: " + pp.keliling());
        System.out.println("Luas Lingkaran: " + lingkaran.luas());
        System.out.println("Keliling Segitiga: " + segitiga.keliling());

        System.out.println("\n--------------------------\n");

        // Uji Coba Bangun Ruang
        kubus kubus = new kubus(5);
        balok balok = new balok(10, 5, 8);
        prisma prisma = new prisma(6, 8, 10, 8, 6, 15);
        Tabung tabung = new Tabung(7, 10);
        
        System.out.println("Volume Kubus: " + kubus.volume());
        System.out.println("Luas Permukaan Balok: " + balok.luasPermukaan());
        System.out.println("Volume Prisma: " + prisma.volume());
        System.out.println("Luas Permukaan Tabung: " + tabung.luasPermukaan());
    }
}