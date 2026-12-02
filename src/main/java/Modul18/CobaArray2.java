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
public class CobaArray2 { // Awal dari kelas CobaArray2
    public static void main(String [] args) { // Awal dari metode utama
        int[] asli; // Deklarasi array asli bertipe integer
        asli = new int[5]; // Menentukan ukuran array asli sebanyak 5 elemen
        double jumlah = 0,rataRata; // Deklarasi variabel jumlah dan rataRata bertipe double
        int maksimum = 0, minimum = 0; // Deklarasi variabel maksimum dan minimum bertipe integer

        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard

        System.out.println("Masukan 5 data bulat"); // Menampilkan pesan untuk memasukkan 5 data bulat
        for(int i = 0; i < 5; i++) { // Perulangan untuk memasukkan 5 data ke dalam array
            System.out.print("Masukan data ke"+(i + 1)+ " : "); // Menampilkan nomor data yang akan dimasukkan
            asli[i] = input.nextInt(); // Menyimpan input ke dalam elemen array asli
        }

        System.out.println("Array bilangan asli :"); // Menampilkan judul array bilangan asli
        for(int i = 0; i < 5; i++) { // Perulangan untuk menampilkan isi array
            System.out.println(asli[i]); // Menampilkan setiap elemen array asli
        }

        for(int j = 0; j < asli.length; j++) { // Perulangan untuk menjumlahkan seluruh elemen array
            jumlah = jumlah + asli[j]; // Menambahkan setiap elemen array ke variabel jumlah
        }

        rataRata = jumlah / asli.length; // Menghitung rata-rata dengan membagi jumlah dengan banyak elemen array

        maksimum = asli[0]; // Menetapkan elemen pertama sebagai nilai maksimum sementara
        minimum = asli[0]; // Menetapkan elemen pertama sebagai nilai minimum sementara

        for(int i = 1; i < asli.length; i++) { // Perulangan untuk mencari nilai maksimum dan minimum mulai dari elemen kedua
            if(asli[i] > maksimum){ // Memeriksa apakah elemen array lebih besar dari nilai maksimum
                maksimum = asli[i]; // Mengubah nilai maksimum jika ditemukan nilai yang lebih besar
            }
            if(asli[i] < minimum){ // Memeriksa apakah elemen array lebih kecil dari nilai minimum
                minimum = asli[i]; // Mengubah nilai minimum jika ditemukan nilai yang lebih kecil
            }
        }

        System.out.println("Jumlah elemen array :"+asli.length); // Menampilkan jumlah elemen array
        System.out.println("Rata rata :"+rataRata); // Menampilkan hasil rata-rata
        System.out.println("Nilai maksimum :"+maksimum); // Menampilkan nilai maksimum
        System.out.println("Minimum :"+minimum); // Menampilkan nilai minimum
    } // Akhir dari metode utama
} 