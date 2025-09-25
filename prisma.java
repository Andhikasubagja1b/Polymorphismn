// File: Prisma.java (di package bangunruang)
package bangunruang;

import bangundatar.segitiga;

public class prisma extends segitiga {
    private double tinggiPrisma;

    public prisma(double alas, double tinggi, double sisiA, double sisiB, double sisiC, double tinggiPrisma) {
        super(alas, tinggi, sisiA, sisiB, sisiC);
        this.tinggiPrisma = tinggiPrisma;
    }

    public double volume() {
        return super.luas() * tinggiPrisma;
    }

    public double luasPermukaan() {
        return (2 * super.luas()) + (super.keliling() * tinggiPrisma);
    }
}
