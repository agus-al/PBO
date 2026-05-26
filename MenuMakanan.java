/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan.pkg3;
import java.util.Scanner;
/**
 *
 * @author AGUS
 */
public class MenuMakanan {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        String menu = null;
        int pilihan, harga=0, porsi;
        System.out.println("--- Menu Makanan ---");
        System.out.println("1. Bakso\n2. Mie Ayam\n3. Rujak");
        System.out.print("Pilihan \t: ");
        pilihan = masuk.nextInt();
        if(pilihan == 1) {
        menu = "Bakso";
        harga = 8000;
    }   else if(pilihan == 2){
        menu = "Mie Ayam";
        harga = 9000;
    }   else if(pilihan == 3){
        menu = "Rujak";
        harga = 6000;
    }
        if(menu == null){
            System.out.println("Pilihan Salah");
        }else{
        System.out.print("Juml Porsi \t: ");
        porsi = masuk.nextInt();
        System.out.println("======================");
        System.out.println("Menu Dipesan");
        System.out.println(menu+" - Rp."+harga+"/porsi");
        harga = harga * porsi;
        System.out.println("Total Bayar \t: Rp. "+harga);
    }
    }
}
