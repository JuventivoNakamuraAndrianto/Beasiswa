/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */
public class mangga { // Awal dari kelas mangga
    public static void main(String [] args) {
        int berat, jumblah, ulang = 1; /* Deklarasi variabel berat, jumblah,
        dan ulang bertipe integer */

        int kecil = 0, sedang = 0, besar = 0; /* Deklarasi variabel kecil bernilai 0,
        sedang bernilai o, dan besar bernilai 0, bertipe integer */

        Scanner A = new Scanner(System.in); // Scanner nerima input dari keyboard
        System.out.print("Masukan jumblah mangga :"); // Tampilin pesan masukan jumblah mangga
        jumblah = A.nextInt(); // Simpan jumblah mangga ke dalam variabel jumblah

        while(ulang <= jumblah) { // Cek nilai ulang, kurang dari sama dengan jumblah
            System.out.print("Masukan berat mangga ke"+ulang+ ":"); /* Tampilin pesan masukan 
            berat mangga ke */
            
            berat = A.nextInt(); // Simpan berat mangga ke dalam variabel berat

            if(berat < 200) { // Cek berat mangga kurang dari 200 gram
                kecil = kecil + 1; // Menambah jumlah mangga kecil
            }
            else if (berat >= 200 && berat < 600) { /* Cek berat mangga lebih dari sama dengan 
                200 gram dan kurang dari 600 gram */
                sedang = sedang + 1; // Menambah jumlah mangga sedang
            }
            else besar = besar + 1; // Menambah jumlah mangga besar

            ulang++; // Menambah nilai ulang agar perulangan berlanjut
        }

        System.out.println("dari 10 mangga yang ditimbang :"); // Tampilin pesan hasil penimbangan
        System.out.println("kecil :"+kecil); // Tampilin jumlah mangga kecil
        System.out.println("sedang :"+sedang); // Tampilin jumlah mangga sedang
        System.out.println("besar :"+besar); // Tampilin jumlah mangga besar
    }
}