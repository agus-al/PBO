/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author AGUS
 */
public class PersegiPanjangEnkapsulasi {
    
    private int panjang;
    private int lebar; 
    private static int jumlahObjek = 0; // Harus static agar dihitung untuk semua objek
    
    // Konstruktor default
    public PersegiPanjangEnkapsulasi(){
        jumlahObjek++;
    }

    // Konstruktor dengan parameter
    public PersegiPanjangEnkapsulasi(int panjangBaru, int lebarBaru){
        this.panjang = panjangBaru;
        this.lebar = lebarBaru; 
        jumlahObjek++;
    }

    // Setter dan Getter untuk panjang
    public void setPanjang(int panjangBaru){
        this.panjang = panjangBaru;
    }
    
    public int getPanjang() {
        return panjang;
    }

    // Setter dan Getter untuk lebar
    public void setLebar(int lebarBaru) {
        this.lebar = lebarBaru;
    }

    public int getLebar() {
        return lebar;
    }

    // Metode untuk mendapatkan jumlah objek (harus static)
    public static int getJumlahObjek() {
        return jumlahObjek;
    }

    // Metode untuk menghitung luas
    public int getLuas(){
        return panjang * lebar;
    }

    // Metode untuk menghitung keliling
    public int getKeliling(){
        return 2 * (panjang + lebar);
    } 

    // Metode utama
    public static void main(String[] args){
        System.out.println("Sebelum membuat objek");
        System.out.println("Jumlah objek = " + PersegiPanjangEnkapsulasi.getJumlahObjek());
        
        // Membuat objek pertama
        PersegiPanjangEnkapsulasi pp1 = new PersegiPanjangEnkapsulasi();
        
        // Mengatur panjang dan lebar sebelum menghitung luas
        pp1.setPanjang(10);
        pp1.setLebar(5);
        
        System.out.println("Luas persegi panjang 1 = " + pp1.getPanjang() + " * " + pp1.getLebar() + " = " + pp1.getLuas());
        System.out.println("Jumlah objek = " + PersegiPanjangEnkapsulasi.getJumlahObjek());

        // Membuat objek kedua untuk memastikan jumlah objek bertambah
        PersegiPanjangEnkapsulasi pp2 = new PersegiPanjangEnkapsulasi(7, 4);
        System.out.println("Luas persegi panjang 2 = " + pp2.getPanjang() + " * " + pp2.getLebar() + " = " + pp2.getLuas());
        System.out.println("Jumlah objek setelah membuat objek kedua = " + PersegiPanjangEnkapsulasi.getJumlahObjek());
    }
}