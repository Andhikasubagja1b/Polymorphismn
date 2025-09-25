// File: Tabung.java (di package bangunruang)
package bangunruang;

import bangundatar.Lingkaran;

public class Tabung extends Lingkaran {
    private double tinggi;

    public Tabung(double jariJari, double tinggi) {
        super(jariJari);
        this.tinggi = tinggi;
    }

    public double volume() {
        return super.luas() * tinggi;
    }

    public double luasPermukaan() {
        return (2 * super.luas()) + (super.keliling() * tinggi);
    }
}