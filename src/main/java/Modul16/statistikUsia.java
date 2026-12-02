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
public class statistikUsia { // Awal dari kelas statistikUsia
    public static void main(String[] args) {

        int diagram, menu, jumlahPenduduk = 0,ulang = 1; /* Deklarasi variabel diagram, menu,
        jumlahPenduduk bernilai 0, dan ulang bernilai 1 bertipe integer */
        int usia = 0, usia0_20 = 0, usia21_40 = 0, usia41_60 = 0, usia61_80 = 0, usia81_100 = 0; /* Deklarasi
        variabel usia dan kelompok usia masing-masing bernilai 0 bertipe integer */
        double kuadrat = 0 ,totalUsia = 0, rataRata = 0, variansi,deviasi; /* Deklarasi variabel
        kuadrat, totalUsia, dan rataRata masing-masing bernilai 0, serta variansi dan deviasi
        bertipe double */

        Scanner input= new Scanner(System.in); // Scanner untuk menerima input dari keyboard

        do { // Ulangi menu selama pilihan menu bukan 5

        System.out.println(" "); // Tampilkan baris kosong
        System.out.println("Menu :"); // Tampilkan menu
        System.out.println(" ");
        System.out.println("1. Memasukkan data usia"); // Tampilkan pilihan memasukkan data usia
        System.out.println("2. Rata rata"); // Tampilkan pilihan menghitung rata-rata
        System.out.println("3. Deviasi standar"); // Tampilkan pilihan menghitung deviasi standar
        System.out.println("4. Diagram batang"); // Tampilkan pilihan menampilkan diagram batang
        System.out.println("5. Keluar"); // Tampilkan pilihan keluar
        System.out.println(" ");
        System.out.print("Pilih menu diatas :"); // Tampilkan pesan untuk memilih menu
        menu = input.nextInt(); // Menyimpan pilihan menu ke dalam variabel menu

        switch(menu) { // Menentukan proses berdasarkan menu yang dipilih

            case 1 :
               do { // Ulangi selama jumlah penduduk kurang dari 0
                  System.out.print("Masukan jumlah penduduk :"); /* Tampilkan pesan 
                  masukan jumlah penduduk */
                  jumlahPenduduk = input.nextInt(); /* Simpan input jumlah penduduk ke
                  variabel jumlahPenduduk */
               } while(jumlahPenduduk < 0); // Ulangi jika jumlah penduduk kurang dari 0

               do {
                  System.out.print("Masukan data usia" +ulang+ ":"); /* Tampilkan pesan masukan 
                  data usia: kedalam ulang */
                  usia = input.nextInt(); // Menyimpan input usia ke dalam variabel usia

                    if( usia <= 20 ) { // Jika usia kurang dari atau sama dengan 20
                    usia0_20++; // Tambahkan jumlah kelompok usia 0-20 sebanyak 1
                    }
                     else if(usia<= 40) { /* Jika usia lebih dari 20 dan kurang dari atau
                     sama dengan 40 */
                     usia21_40++; // Tambahkan jumlah kelompok usia 21-40 sebanyak 1
                    }
                     else if(usia<= 60) { /* Jika usia lebih dari 40 dan kurang dari atau 
                     sama dengan 60 */
                     usia41_60++; // Tambahkan jumlah kelompok usia 41-60 sebanyak 1
                    }
                     else if(usia<= 80) { /* Jika usia lebih dari 60 dan kurang dari atau 
                     sama dengan 80 */
                     usia61_80++; // Tambahkan jumlah kelompok usia 61-80 sebanyak 1
                    }
                     else if(usia<= 100) { /* Jika usia lebih dari 80 dan kurang dari atau 
                     sama dengan 100 */
                     usia81_100++; // Tambahkan jumlah kelompok usia 81-100 sebanyak 1
                    }

                     ulang++; // Tambahkan nilai ulang sebanyak 1
                     totalUsia = totalUsia + usia; // jumlahkan seluruh data usia
                     kuadrat = kuadrat + usia * usia; // Jumlahkan hasil kuadrat data usia

               }while(ulang <= jumlahPenduduk); /* Ulangi selama nilai ulang belum lebih dari 
               jumlah penduduk */
                break; // Menghentikan proses pada case 1

            case 2 :
                rataRata = totalUsia / jumlahPenduduk; // Menghitung rata-rata dari data usia
                System.out.println("rataRata :"+rataRata); // Tampilkan hasil rata-rata
                break; // Menghentikan proses pada case 2

            case 3 :
                variansi = (kuadrat - jumlahPenduduk * (rataRata * rataRata)) / jumlahPenduduk; 
                // Menghitung nilai variansi
                deviasi = Math.sqrt(variansi); // Menghitung deviasi standar dari variansi
                System.out.println("deviasi standard :"+deviasi); /* Tampilkan hasil deviasi 
                standar */
                break; // Menghentikan proses pada case 3

            case 4 :

                  System.out.print("0-20 :"); // Tampilkan kelompok usia 0-20
                  for(int j = 0; j < usia0_20; j++) { // Ulangi sebanyak jumlah penduduk usia 0-20
                   System.out.print("*"); // Tampilkan tanda bintang
                 }
                  System.out.println(); // Pindah ke baris berikutnya

                    System.out.print("21-40 :"); // Tampilkan kelompok usia 21-40
                      for(int j = 0; j < usia21_40; j++) { /* Ulangi sebanyak jumlah 
                      penduduk usia 21-40 */
                       System.out.print("*"); // Tampilkan tanda bintang
                    }
                    System.out.println(); // Pindah ke baris berikutnya

                     System.out.print("41-60:"); // Tampilkan kelompok usia 41-60
                       for(int j = 0; j < usia41_60; j++) { /* Ulangi sebanyak jumlah 
                       penduduk usia 41-60 */
                        System.out.print("*"); // Tampilkan tanda bintang
                    }
                    System.out.println(); // Pindah ke baris berikutnya

                     System.out.print("61-80 :"); // Tampilkan kelompok usia 61-80
                      for(int j = 0; j < usia61_80; j++) { /* Ulangi sebanyak jumlah
                      penduduk usia 61-80 */
                       System.out.print("*"); // Tampilkan tanda bintang
                      }
                    System.out.println(); // Pindah ke baris berikutnya

                     System.out.print("80-100 :"); // Tampilkan kelompok usia 81-100
                          for (int j = 0; j < usia81_100; j++) { /*D Ulangi sebanyak jumlah 
                          penduduk usia 81-100 */
                              System.out.print("*"); // Tampilkan tanda bintang
                          }
                   System.out.println(); // Pindah ke baris berikutnya

                 System.out.println(); // Tampilkan baris kosong
        }
        
        } while(menu != 5); // Ulangi menu selama pilihan menu bukan 5
    }
}