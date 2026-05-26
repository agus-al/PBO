/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AbstrackdanInterface;

/**
 *
 * @author AGUS
 */
   public class Fakultas extends Kampus implements Informatika, Siskom {
       @Override
    public void dekan1() {
        System.out.println("Dekan Fakultas Informatika: Abdi Pandu Kusuma, S.Kom, M.Kom");
    }

    @Override
    public void dosen1() {
        System.out.println("Dosen Informatika: Dr. Saiful Nur B, S.Kom, M.Kom");
    }

    @Override
    public void mhs1() {
        System.out.println("Mahasiswa Informatika: Agus Alvianto, S.Pt.");
    }

    @Override
    public void dekan2() {
        System.out.println("Dekan Fakultas Siskom: M. Taofik Chulkamdi, S.Kom, M.T.");
    }

    @Override
    public void dosen2() {
        System.out.println("Dosen Siskom: Udkhiati Mawaddah, S.Kom, M.Kom");
    }

    @Override
    public void mhs2() {
        System.out.println("Mahasiswa Siskom: NIcholas Saputra, ST.");
    }
} 

