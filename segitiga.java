// File: Segitiga.java (di package bangundatar)
package bangundatar;

import bangun.bangun;

public class segitiga extends bangun {
    private double alas;
    private double tinggi;
    private double sisiA, sisiB, sisiC;

    public segitiga(double alas, double tinggi, double sisiA, double sisiB, double sisiC) {
        this.alas = alas;
        this.tinggi = tinggi;
        this.sisiA = sisiA;
        this.sisiB = sisiB;
        this.sisiC = sisiC;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    @Override
    public double keliling() {
        return sisiA + sisiB + sisiC;
    }
}