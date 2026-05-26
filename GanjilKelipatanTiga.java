/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prak_Seleksi_Kondisi;

/**
 *
 * @author AGUS
 */
public class GanjilKelipatanTiga {
   public static void main(String[] args) {
        System.out.println("Bilangan ganjil yang merupakan kelipatan 3 antara 1 sampai 50:");

        for (int i = 1; i <= 50; i++) {
            if (i % 2 != 0 && i % 3 == 0) {
                System.out.println(i);
            }
        }
    }
} 

