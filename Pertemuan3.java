/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan.pkg3;

/**
 *
 * @author AGUS
 */
import java.util.Scanner;
public class Pertemuan3 {
    public static void main(String[] args) {
        Scanner masuk = new Scanner (System.in);
        System.out.print("total = ");
       double total = masuk.nextDouble();
        System.out.println("Belanja = Rp."+total);
        if (total >=600000){
            System.out.println("dapat diskon 20%");
            double diskon = 20 * total / 100;
            total-=diskon;
          }else if (total >= 250000){
            System.out.println("dapat diskon 10%");
            double diskon = 10 * total / 100;
            total-=diskon;  
        }else if (total >= 100000){
            System.out.println("dapat diskon 10%");
            double diskon = 10 * total / 100;
            total-=diskon;
        } else {
            System.out.println("tidak dapat diskon");
        }
        System.out.println("Akhir = Rp. "+ total);
    }
    
}
