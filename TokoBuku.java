/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

import java.util.Scanner;

/**
 *
 * @author AGUS
 */

public class TokoBuku {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Buku[] daftarBuku = new Buku[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Input data buku ke-" + (i + 1));
            Buku buku = new Buku();
            System.out.print("Judul buku        : ");
            buku.judul = input.nextLine();
            System.out.print("Nama pengarang    : ");
            buku.pengarang = input.nextLine();
            System.out.print("Penerbit          : ");
            buku.penerbit = input.nextLine();
            System.out.print("Tahun cetak       : ");
            buku.tahunCetak = Integer.parseInt(input.nextLine());
            System.out.print("Kategori (s/r/d/a): ");
            buku.kategori = input.nextLine().toLowerCase().charAt(0);

            daftarBuku[i] = buku;
            System.out.println();
        }

        System.out.println("\n--- Daftar Buku ---");
        for (Buku b : daftarBuku) {
            b.tampilkanData();
        }

        input.close(); 
    }
}
