// File: PersegiPanjang.java (di package bangundatar)
package bangundatar;

import bangun.bangun;

public class persegipanjang extends bangun {
    protected double panjang;
    protected double lebar;

    public persegipanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }

    @Override
    public double keliling() {
        return 2 * (panjang + lebar);
    }
}