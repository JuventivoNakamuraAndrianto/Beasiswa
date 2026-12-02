/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;

/**
 *
 * @author JUVE
 */
public class usiaArray { // Awal dari kelas usiaArray
    public static void main(String [] args){ // Awal dari metode utama
        int[] usia1 = {18, 39, 45, 50, 65, 70, 90}; // Deklarasi array usia1 dengan 7 elemen
        int[] usia2 = {20, 32, 54, 66, 75, 80, 85, 89, 90, 95, 96}; // Deklarasi array usia2 dengan 11 elemen
        int[] usiaGabung = new int[18]; // Deklarasi array usiaGabung untuk menampung 18 elemen
        int i = 0, j = 0, k = 0; // Menetapkan nilai awal indeks i, j, dan k menjadi 0

        while(i < usia1.length && j < usia2.length) { // Perulangan selama kedua array masih memiliki elemen
            if(usia1[i] < usia2[j]) { // Memeriksa apakah elemen usia1 lebih kecil dari elemen usia2
                usiaGabung[k] = usia1[i]; // Memasukkan elemen usia1 ke dalam array usiaGabung
                i++; // Berpindah ke elemen berikutnya pada array usia1
                k++; // Berpindah ke posisi berikutnya pada array usiaGabung
            } else { // Jika elemen usia1 lebih besar atau sama dengan elemen usia2
                usiaGabung[k] = usia2[j]; // Memasukkan elemen usia2 ke dalam array usiaGabung
                j++; // Berpindah ke elemen berikutnya pada array usia2
                k++; // Berpindah ke posisi berikutnya pada array usiaGabung
            }
        } 

        while(i < usia1.length) { // Perulangan jika masih ada elemen tersisa pada array usia1
            usiaGabung[k] = usia1[i]; // Memasukkan sisa elemen usia1 ke dalam array usiaGabung
            i++; // Berpindah ke elemen berikutnya pada array usia1
            k++; // Berpindah ke posisi berikutnya pada array usiaGabung
        }

        while(j < usia2.length){ // Perulangan jika masih ada elemen tersisa pada array usia2
            usiaGabung[k] = usia2[j]; // Memasukkan sisa elemen usia2 ke dalam array usiaGabung
            j++; // Berpindah ke elemen berikutnya pada array usia2
            k++; // Berpindah ke posisi berikutnya pada array usiaGabung
        }

        System.out.print("Usia gabungan :"); // Menampilkan judul hasil penggabungan
        for(int L = 0; L < usiaGabung.length; L++){ // Perulangan untuk menampilkan seluruh elemen array usiaGabung
            System.out.print(+usiaGabung[L]+ " "); // Menampilkan setiap elemen array usiaGabung
        }
    } // Akhir dari metode utama
} 