/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Enkapsulassi;

/**
 *
 * @author AGUS
 */
public class Warung {
    public String makanan, minuman;


        public String getMakanan() {
            return makanan;
        }

        public void setMakanan(String makanan) {
            this.makanan = makanan;
        }

        public String getMinuman() {
            return minuman;
        }

        public void setMinuman(String minuman) {
            this.minuman = minuman;
        }
    
     
    public static void main(String[] args) {
        Warung warung = new Warung ();
warung.setMakanan("Nasi Goreng");
warung.setMinuman("SOda");
        
        System.out.println(warung.getMakanan());
        System.out.println(warung.getMinuman());
    }  
}
