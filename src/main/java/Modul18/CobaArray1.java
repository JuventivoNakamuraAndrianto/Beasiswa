/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */
public class CobaArray1 { // Awal dari kelas CobaArray1
    public static void main(String[] args) { // Awal dari metode utama
        int[] asli, cadangan; // Deklarasi array asli dan cadangan bertipe integer
        asli = new int[5]; // Menentukan ukuran array asli sebanyak 5 elemen
        cadangan = new int[5]; // Menentukan ukuran array cadangan sebanyak 5 elemen
        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard
        System.out.println("Masukan 5 data bulat :"); // Menampilkan pesan untuk memasukkan 5 data bulat

        for(int i = 0; i < 5; i++){ // Perulangan untuk memasukkan 5 data ke array asli
            System.out.print("Data ke"+(i+1)+":"); // Menampilkan nomor data yang akan dimasukkan
            asli[i] = input.nextInt(); // Menyimpan input ke dalam elemen array asli
        }

        for(int j = 0; j < 5; j++){ // Perulangan untuk menyalin isi array asli ke array cadangan
            cadangan[j] = asli[j]; // Menyalin elemen array asli ke elemen array cadangan
        }

        System.out.println("Array asli: "); // Menampilkan judul array asli
        for (int i = 0; i < 5; i++) { // Perulangan untuk menampilkan isi array asli
            System.out.println(asli[i]); // Menampilkan setiap elemen array asli
        }

        System.out.println("Array cadangan: "); // Menampilkan judul array cadangan
        for (int i = 0; i < 5; i++) { // Perulangan untuk menampilkan isi array cadangan
            System.out.println(cadangan[i]); // Menampilkan setiap elemen array cadangan
        }
    } // Akhir dari metode utama
} 