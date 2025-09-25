// File: Kubus.java (di package bangunruang)
package bangunruang;

import bangundatar.persegi;

public class kubus extends persegi {
    public kubus(double sisi) {
        super(sisi);
    }

    public double volume() {
        return super.luas() * super.sisi;
    }

    public double luasPermukaan() {
        return 6 * super.luas();
    }
}