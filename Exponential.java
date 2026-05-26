/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AGUS
 */
public class Exponential {

    
    public Exponential() {
        System.out.println("Korin tanpa paran");
    }
    

    public Exponential(double a, double b) {
        hitung(a, b);
    }
    
    static double hasil;
    public static void main(String[] args) {
        //namaClass namaobj = new namaConstructor ();
        Exponential exponential = new Exponential ();
        System.out.println(exponential.hitung(3));
                exponential.hitung (3);
        Exponential coba = new Exponential(4, 3);
        System.out.println(exponential.hitung(4, 3));
    }
    private double hitung (int i) {
        hasil = Math.pow(i, 2);
        return hasil = Math.pow(i, 2);    
    }
   private double hitung (double i, double j) {
        hasil = Math.pow(j, 2);
        return hasil = Math.pow(i, j);    
    }
    
    
}

