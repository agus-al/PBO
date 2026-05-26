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
public class SwitchcaseGender {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        System.out.print("input (L/P) : ");
        String pil = masuk.nextLine();
        switch(pil){
            case "L" :
                System.out.println("Laki-laki");
                break;
            case "P" :
                System.out.println("Perempuan");
                break;
            default :
                System.out.println("Pilihan Salah");
                break;
        }
    }
}
