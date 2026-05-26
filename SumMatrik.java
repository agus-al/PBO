/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Prak4;

/**
 *
 * @author AGUS
 */
public class SumMatrik {
    public static void main(String[] args) {
        int [] [] n = { {2, 5}, {7, 1} };
        int [] [] m = { {1, 2}, {9, 1} };
        int [] [] total = new int[2][2];
        
        for(int i=0;i<n.length;i++){
           for(int j=0; j<m.length;j++){
               total [i][j] = n[i][j] + m[i][j];
           }
}
    for(int i=0;i<n.length;i++){
           for(int j=0; j<m.length;j++){
               System.out.print(total[i][j]+" ");
}
            System.out.println();
}
}       
}
