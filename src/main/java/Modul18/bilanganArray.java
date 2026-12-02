/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;

/**
 *
 * @author JUVE
 */
public class bilanganArray { // Awal dari kelas bilanganArray
    public static void main(String[] args){
        int[] bil = {23, 26, 30, 32, 33, 69, 50, 70, 80, 55, 76, 53, 21}; // Deklarasi array bilangan
        int[] ganjil = new int[6]; // Menyediakan array untuk 6 bilangan ganjil
        int[] genap = new int[7]; // Menyediakan array untuk 7 bilangan genap
        int j = 0, k = 0; // Deklarasi indeks untuk array genap dan ganjil

        for(int i = 0; i < bil.length; i++) { // Perulangan untuk memeriksa seluruh isi array bil
            if(bil[i] % 2 == 0) { // Memeriksa apakah bilangan habis dibagi 2
               genap[j] = bil[i]; // Memasukkan bilangan ke array genap
               j++; // Menambah indeks array genap
            } else {
                ganjil[k] = bil[i]; // Memasukkan bilangan ke array ganjil
                k++; // Menambah indeks array ganjil
              }
        }
        System.out.print("Bilangan ganjil :"); // Menampilkan keterangan bilangan ganjil
        for(int L = 0; L < ganjil.length ; L++) { // Perulangan untuk menampilkan isi array ganjil
           System.out.print(+ganjil[L]+ " "); // Menampilkan setiap bilangan ganjil
        }
        System.out.println(" "); // Pindah ke baris berikutnya

        System.out.print("Bilangan genap :"); // Menampilkan keterangan bilangan genap
        for(int m = 0; m < genap.length; m++) { // Perulangan untuk menampilkan isi array genap
            System.out.print(+genap[m]+ " "); // Menampilkan setiap bilangan genap
        }
    }
} 