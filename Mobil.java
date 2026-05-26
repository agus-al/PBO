/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InstansiasiDanOverloading;

/**
 *
 * @author AGUS
 */
public class Mobil {
String pabrikan, tipe, warna;
    
    
    public static void main(String[] args) {
        //instansiasi = pembentukan object dari classs
        //instance
        //syntax instansiasi
        //namaClass namaObject = new namaContructor
        Mobil mobil1 = new Mobil ();
        mobil1.pabrikan = "Honda";
        mobil1.warna = "putih";
        mobil1.tipe = "Jazz";
        mobil1.maju();
        mobil1.mundur();
        System.out.println("Mobil 1 - Tipe: " + mobil1.tipe + ", Pabrikan: " + mobil1.pabrikan + ", Warna: " + mobil1.warna);
        
        Mobil mobil2 = new Mobil ();
        mobil2.pabrikan = "Toyota";
        mobil2.warna = "hitam";
        mobil2.tipe = "Avanza";
        mobil2.maju();
        mobil2.mundur();
        System.out.println("Mobil 2 - Tipe: "+ mobil2.tipe + ", Pabrikan: " + mobil2.pabrikan + ", Warna:" + mobil2.warna);
        
    }

    private void maju() {
        System.out.println("Masukkan gigi 1");
    }

    private void mundur() {
        System.out.println("MAsukkan gigi R");
    }
    
}
