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
public class LulusUjian {
    public static void main(String[] args) {
        double mtk, bind, bing, ipa, jml, rata, kkm;
        Scanner masuk = new Scanner(System.in);
        System.out.print("mtk \t: ");
        mtk = masuk.nextDouble();
        System.out.print("bind \t: ");
        bind = masuk.nextDouble();
        System.out.print("bing \t: ");
        bing = masuk.nextDouble();
        System.out.print("ipa \t: ");
        ipa = masuk.nextDouble();
        kkm = 75;
        jml = mtk + bind + bing + ipa;
        rata = jml / 4;
        System.out.println("rata \t: "+rata);
        if(rata >= kkm){
            System.out.println("Tuntas");
        }else{
            System.out.println("Tidak Tuntas");
        }
    }
}
