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
public class Hipertensi {
    public static void main(String[] args) {
        String masukan = JOptionPane.showInputDialog("Masukkan tekanan darah anda (mmHg): ");
          //parsing   
           int tekananDarah = Integer.parseInt(masukan);
           if (tekananDarah > 140) {
               System.out.println("Anda kebanyakan kambing");
        }
    }
            
}
