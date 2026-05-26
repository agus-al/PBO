/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ScannerKeyborad;

/**
 *
 * @author AGUS
 */
import java.util.Scanner;

class Pajak {
    private String vendor;
    private String tipe;
    private double harga;
    
    public Pajak() {}
    
    public Pajak(String vendor, String tipe, double harga) {
        this.vendor = vendor;
        this.tipe = tipe;
        this.harga = harga;
    }
    
    public String getVendor() {
        return vendor;
    }
    
    public void setVendor(String vendor) {
        this.vendor = vendor;
    }
    
    public String getTipe() {
        return tipe;
    }
    
    public void setTipe(String tipe) {
        this.tipe = tipe;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    public double hitungPPN() {
        if (harga > 4500000) {
            return harga * 0.05;
        } else if (harga > 4200000 && harga <= 4500000) {
            return harga * 0.02;
        } else if (harga > 4000000) {
            return harga * 0.01;
        } else {
            return harga * 0.005;
        }
    }
    
    public double hargaSetelahPPN() {
        return harga + hitungPPN();
    }
    
    public void tampilkanInfo() {
        System.out.println("Vendor: " + vendor);
        System.out.println("Tipe: " + tipe);
        System.out.println("Harga: Rp" + String.format("%,.2f", harga));
        System.out.println("PPN: Rp" + String.format("%,.2f", hitungPPN()));
        System.out.println("Total Harga Setelah PPN: Rp" + String.format("%,.2f", hargaSetelahPPN()));
        System.out.println("----------------------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pajak pajak = new Pajak();
        
        System.out.print("Masukkan Vendor: ");
        pajak.setVendor(scanner.nextLine());
        
        System.out.print("Masukkan Tipe: ");
        pajak.setTipe(scanner.nextLine());
        
        System.out.print("Masukkan Harga: Rp ");
        pajak.setHarga(scanner.nextDouble());
        
        System.out.println("\nInformasi Pajak:");
        pajak.tampilkanInfo();
        
        scanner.close();
    }
}
