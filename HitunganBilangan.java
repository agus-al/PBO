/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prak4;

import javax.swing.JOptionPane;

/**
 *
 * @author AGUS
 */
public class HitunganBilangan {
    public static void main(String[] args) {
        int i=1, ganjil=0, genap=0;
        int totalGanjil=0;
        int totalGenap=0;
        String input = JOptionPane.showInputDialog("Masukkan nilai n :");
        int n = Integer.parseInt(input);
        while (i<=n) {
           if (i%2==0) {
               genap++;
               totalGenap += i;
              }else{
               ganjil++;
               totalGanjil +=i;
           }
           i++;
        }
        System.out.println("Nilai bil.ganjil genap antara 1 sampai "+n);
        System.out.println("Banyak bil.ganjil: "+ganjil);
        System.out.println("Banyak bil.genap: "+genap);
        System.out.println("Total nilai bil.ganjil: "+totalGanjil);
        System.out.println("Total nilai bil.genap: "+totalGenap);
         
    }
    
}
