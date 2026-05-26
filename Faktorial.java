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
public class Faktorial {
    public static void main(String[] args) {
        int faktorial = 1;
        String input = JOptionPane.showInputDialog("Masukkan nilai n :");
        int n = Integer.parseInt(input);
        
        // for(int i=1;i<n;i++){ 
           for(int i=0;i<=n;i++){
            faktorial+= faktorial*i;
        }
         System.out.println("Nilai "+ n +"! = " + faktorial);       
    }
}
