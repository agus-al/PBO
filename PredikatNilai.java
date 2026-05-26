/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan.pkg3;

/**
 *
 * @author AGUS
 */
import java.util.Scanner;
public class PredikatNilai {
    public static void main(String[] args) {
        int nilai;
        Scanner masuk = new Scanner(System.in);
        System.out.print("Masukkan Nilai : ");
        nilai = masuk.nextInt();
        String predikat = null;
        if(nilai >100){
            predikat = "Nilai Overload";
          }else if(nilai <= -1) {
            predikat = "Nilai Salah";  
        }else if(nilai >= 85){   
           predikat = "Amat Baik";
        }else if(nilai >= 75){
           predikat = "Baik";    
        }else if(nilai >= 60) {
           predikat = "Cukup";   
        }else if(nilai < 60) {
          predikat = "Kurang";
        
        }
        
        System.out.println("===============");
        System.out.println("-----OUTPUT-----");
        System.out.println("================");
        System.out.println("Nilai \t\t= "+nilai);
        System.out.println("Predikat \t= "+predikat);
    }
}
