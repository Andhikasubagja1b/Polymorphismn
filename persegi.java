// File: Persegi.java (di dalam package bangundatar)

package bangundatar;

// Mengubah 'extends Bangun' menjadi 'implements BangunDatar'
import bangun.BangunDatar;

public class persegi extends Bangundatar {
    protected double sisi;

    public persegi(double sisi) {
        this.sisi = sisi;
    }

    public double luas() {
        return sisi * sisi;
    }

    public double keliling() {
        return 4 * sisi;
    }
}