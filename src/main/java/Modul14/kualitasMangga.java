/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */
public class kualitasMangga { // Awal dari kelas kualitasMangga
    public static void main(String [] args) { // Awal program utama
        int berat, jumblah, ulang = 1; /* Deklarasi variabel berat, jumblah, dan 
        ulang dengan nilai awal 1 bertipe integer
        */
        int biasa = 0,bagus = 0,unggul = 0; /*  Deklarasi variabel biasa,bagus,unggul
        masing masing bernilai 0,bertipe integer
        */

        Scanner A = new Scanner(System.in); // Scanner untuk menerima input dari keyboard
        System.out.print("Masukan jumblah mangga :"); /* tampilkan pesan untuk memasukkan 
        jumlah mangga */
        jumblah = A.nextInt(); // Menyimpan input jumlah mangga ke dalam variabel jumblah

          do { // Perulangan untuk memproses setiap mangga
            do { // Perulangan untuk memasukkan berat mangga
              System.out.print("Masukan berat mangga ke"+ulang+ ":"); /* Menampilkan pesan untuk 
              memasukkan berat mangga */
              berat = A.nextInt(); // Menyimpan input berat ke dalam variabel berat
          } while(berat < 0); // Mengulang jika berat mangga kurang dari 0

             if(berat < 500) { // Jika berat mangga kurang dari 500 gram
                biasa = biasa + 1; // Menambah jumlah mangga kualitas biasa
             }
             else if (berat >= 500 && berat < 750) { /* Jika berat mangga 500 sampai kurang 
                dari 750 gram */
                bagus = bagus + 1; // Menambah jumlah mangga kualitas bagus
             }
             else if (berat >= 750) { // Jika berat mangga 750 gram atau lebih
                 unggul = unggul + 1; // Menambah jumlah mangga kualitas unggul
             }

               ulang++; // Menambah nomor urutan mangga
             } while (ulang <= jumblah); /* Mengulang selama nomor mangga belum melebihi jumlah 
               yang dimasukkan */

        System.out.println("dari semua mangga :"); // Tampilkan pesan dari semua mangga
        System.out.println("kualitas biasa,akan di buat juice:"+biasa); /* Tampilkan pesan kualitas
        biasa,akan dibuat juice */
        System.out.println("kualitas bagus,akan di jual dalam negri :"+bagus); /* Tampilkan pesan 
        kualitas bagus,akan di jual dalam negri */
        System.out.println("kualitas unggul,akan di ekspor :"+unggul); /* Tampilkan pesan kualitas
        unggul,akan di ekspor */
        
    }
}