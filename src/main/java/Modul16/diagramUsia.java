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
public class diagramUsia { // Awal dari kelas diagramUsia
    public static void main(String[] args) {

       int usia,jumlah; // Deklarasi variabel usia dan jumlah bertipe integer
       int usia0_20 = 0, usia21_40 = 0, usia41_60 = 0, usia61_80 = 0, usia80_100 = 0; /* Deklarasi 
       variabel menghitung jumlah penduduk berdasarkan kelompok usia, masing-masing bernilai 0 
       bertipe integer  */

       Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard

       do {
       System.out.print("Jumlah penduduk :"); // Tampilkan pesan Jumlah penduduk:
       jumlah = input.nextInt(); // Simpan input jumlah penduduk ke dalam variabel jumlah
       } while(jumlah < 0); // Ulangi selama jumlah penduduk kurang dari 0

       for(int i = 1; i <= jumlah; i++) { // Ulangi selama nilai i belum lebih dari jumlah penduduk
           System.out.print(" Usia warga "+i+ ":"); // Tampilkan pesan masukan usia warga:
           usia = input.nextInt(); // Menyimpan input usia ke dalam variabel usia

           if(usia <= 20) { // Jika usia kurang dari atau sama dengan 20
               usia0_20++; // Tambahkan jumlah penduduk kelompok usia 0-20 sebanyak 1
           }
            else if(usia >= 21 && usia <= 40) { // Jika usia berada di antara 21 sampai 40
               usia21_40++; // Tambahkan jumlah penduduk kelompok usia 21-40 sebanyak 1
           }
            else if(usia >= 41 && usia <= 60) { // Jika usia berada di antara 41 sampai 60
                usia41_60++; // Tambahkan jumlah penduduk kelompok usia 41-60 sebanyak 1
           }
            else if(usia >= 61 && usia <= 80) { // Jika usia berada di antara 61 sampai 80
                usia61_80++; // Tambahkan jumlah penduduk kelompok usia 61-80 sebanyak 1
           }
            else if(usia >= 81 && usia <= 100) { // Jika usia berada di antara 81 sampai 100
                usia80_100++; // Tambahkan jumlah penduduk kelompok usia 81-100 sebanyak 1
           }
       }

         System.out.println("Distribusi usia penduduk diatas adalah :"); /* Tampilkan pesan 
         distribusi usia penduduk diatas adalah: */

          for(int i = 1; i <= 5; i++) { // Ulangi sebanyak 5 kali 

              if(i == 1) { // Jika nilai i sama dengan 1
                 System.out.print("0-20 :"); // Tampilkan kelompok usia 0-20
                 for(int j = 1; j <= usia0_20; j++) { // Ulangi sebanyak jumlah penduduk usia 0-20
                  System.out.print("*"); // Tampilkan tanda bintang
                 }
              }
              else if (i == 2) { // Jika nilai i sama dengan 2
                    System.out.print("21-40 :"); // Tampilkan kelompok usia 21-40
                    for(int j = 1; j <= usia21_40; j++) { /* Ulangi sebanyak jumlah
                    penduduk usia 21-40 */
                       System.out.print("*"); // Tampilkan tanda bintang
                    }
              }
              else if (i == 3) { // Jika nilai i sama dengan 3
                    System.out.print("41-60:"); // Tampilkan kelompok usia 41-60
                    for(int j = 1; j <= usia41_60; j++) { /* Ulangi sebanyak jumlah 
                    penduduk usia 41-60 */
                       System.out.print("*"); // Tampilkan tanda bintang
                    }
              }
              else if (i == 4) { // Jika nilai i sama dengan 4
                    System.out.print("61-80 :"); // Tampilkan kelompok usia 61-80
                    for(int j = 1; j <= usia61_80; j++) { /* Ulangi sebanyak jumlah 
                    penduduk usia 61-80 */
                       System.out.print("*"); // Tampilkan tanda bintang
                    }
              }
              else if (i == 5) { // Jika nilai i sama dengan 5
                    System.out.print("80-100 :"); // Tampilkan kelompok usia 81-100
                    for(int j = 1; j <= usia80_100; j++) { /* Ulangi sebanyak jumlah 
                    penduduk usia 81-100 */
                       System.out.print("*"); // Tampilkan tanda bintang
                    }
              }
              System.out.println(); // Pindah ke baris berikutnya
          }
    }
}