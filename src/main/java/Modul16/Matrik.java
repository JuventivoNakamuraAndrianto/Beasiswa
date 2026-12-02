/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */

public class Matrik { // Awal dari kelas Matrik
    public static void main(String[] args) { 

        int total; // Deklarasi variabel total bertipe integer

        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard
        System.out.print("Masukan total nilai :"); // Tampilkan pesan masukan total nilai
        total = input.nextInt(); // Simpan input total nilai ke dalam variabel total

        for(int j = 1; j <= total; j++ ) { /* Ulangi perulangan selama nilai j belum lebih 
        dari total */

           for(int i = 1; i <= total; i++) // Ulangi perulangan untuk menentukan kolom matriks

               if(j == i) { // Periksa apakah nilai j sama dengan nilai i
                  System.out.print(" "+1); // Tampilkan angka 1 jika nilai j sama dengan i
               }
               else { // Jika nilai j tidak sama dengan i
                   System.out.print(" "+0); // Tampilkan angka 0
               }

            System.out.println(" "); // Pindah ke baris berikutnya setelah perulangan kolom selesai

        }

    } 

} 
