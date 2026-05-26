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
public class LoopingHalo {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        int awal, akhir;
            System.out.println("Range Aangka");
            System.out.print("awal : ");
            awal = masuk.nextInt();
            System.out.print("akhir : ");
            akhir = masuk.nextInt();
            for(int a = awal; a <= akhir; a++){
                System.out.print(a+ " ");
                
            }
        
    }
}
