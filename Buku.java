/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author AGUS
 */

import java.util.Scanner;
class Buku {
    String judul;
    String pengarang;
    String penerbit;
    int tahunCetak;
    char kategori;

    public void tampilkanData() {
        System.out.println("Judul         : " + judul);
        System.out.println("Pengarang     : " + pengarang);
        System.out.println("Penerbit      : " + penerbit);
        System.out.println("Tahun Cetak   : " + tahunCetak);
        System.out.println("Kategori      : " + deskripsiKategori(kategori));
        System.out.println("------------------------------");
    }

    private String deskripsiKategori(char kategori) {
        switch (kategori) {
            case 's':
                return "Semua Umur";
            case 'r':
                return "Remaja";
            case 'd':
                return "Dewasa";
            case 'a':
                return "Anak-anak";
            default:
                return "Kategori tidak valid";
        }
    }
}
