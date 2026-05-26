
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;


class PersegiPanjang {
    // Variabel instance
    private double panjang;
    private double lebar;

    // Konstruktor
    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    // Method untuk menghitung luas
    public double hitungLuas() {
        return panjang * lebar;
    }

    // Method untuk menampilkan informasi
    public void tampilkanInfo() {
        System.out.println("Panjang: " + panjang);
        System.out.println("Lebar: " + lebar);
        System.out.println("Luas: " + hitungLuas());
    }
   }
public class tampilkanInfo {
    public static void main(String[] args) {
        // Membuat objek PersegiPanjang
        PersegiPanjang pp = new PersegiPanjang(10, 5);
        
        // Menampilkan informasi luas
        pp.tampilkanInfo();
    }
}

    

