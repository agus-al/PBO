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
public class HitungTotal {
    public static void main(String[] args) {
        int number, jumlah=0;
        System.out.print("Nilai input: ");
        do{
            String input = JOptionPane.showInputDialog("Masukkan angka :");
            number = Integer.parseInt(input);
            if(number%5==0 ) {
                jumlah-=2;
                } else {
                jumlah += number;
            }
            System.out.print(number+" ");
        }while(number!=5);
        System.out.println("\nTotal: "+jumlah);
    }
}
