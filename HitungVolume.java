/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prak_Seleksi_Kondisi;

import javax.swing.JOptionPane;

/**
 *
 * @author AGUS
 */
public class HitungVolume {
    public static void main(String[] args) {
        String menu = JOptionPane.showInputDialog(
            "Pilih bangun ruang:\n" +
            "1. Balok\n" +
            "2. Kubus\n" +
            "3. Tabung\n" +
            "Masukkan pilihan (1/2/3):"
        );
        
        int pilihan = Integer.parseInt(menu);
        double volume = 0;
        
        switch (pilihan) {
            case 1:
                // Balok
                double panjang = Double.parseDouble(JOptionPane.showInputDialog("Masukkan panjang balok:"));
                double lebar = Double.parseDouble(JOptionPane.showInputDialog("Masukkan lebar balok:"));
                double tinggi = Double.parseDouble(JOptionPane.showInputDialog("Masukkan tinggi balok:"));
                volume = panjang * lebar * tinggi;
                break;
            case 2:
                // Kubus
                double sisi = Double.parseDouble(JOptionPane.showInputDialog("Masukkan sisi kubus:"));
                volume = sisi * sisi * sisi;
                break;
            case 3:
                // Tabung
                double jariJari = Double.parseDouble(JOptionPane.showInputDialog("Masukkan jari-jari tabung:"));
                double tinggiTabung = Double.parseDouble(JOptionPane.showInputDialog("Masukkan tinggi tabung:"));
                volume = Math.PI * jariJari * jariJari * tinggiTabung;
                break;
            default:
                JOptionPane.showMessageDialog(null, "Pilihan tidak valid!");
                System.exit(0); // Keluar program
        }
        
        JOptionPane.showMessageDialog(null, "Volume bangun ruang adalah: " + volume);
    }
} 

