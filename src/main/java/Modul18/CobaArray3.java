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
public class CobaArray3 { // Awal dari kelas CobaArray3
    public static void main(String[] args) { // Awal dari metode utama
        double[] asli; // Deklarasi array asli bertipe double
        double rataRata, jumlah = 0, maksimum = 0, minimum = 0; // Deklarasi variabel rata-rata, jumlah, maksimum, dan minimum bertipe double
        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard

        System.out.print("Masukan total nilai :"); // Menampilkan pesan untuk memasukkan jumlah data
        int n = input.nextInt(); // Menyimpan input jumlah data ke dalam variabel n
        asli = new double[n]; // Menentukan ukuran array berdasarkan nilai n

        for(int i = 0; i < n; i++){ // Perulangan untuk memasukkan data ke dalam array
            System.out.print("Masukan nilai ke"+(i + 1)+ " : "); // Menampilkan nomor data yang akan dimasukkan
            asli[i] = input.nextDouble(); // Menyimpan input ke dalam elemen array asli
            jumlah = jumlah + asli[i]; // Menjumlahkan setiap elemen array
        }

        rataRata = jumlah / asli.length; // Menghitung rata-rata dengan membagi jumlah seluruh data dengan banyak elemen array

        maksimum = asli[0]; // Menetapkan elemen pertama sebagai nilai maksimum sementara
        minimum = asli[0]; // Menetapkan elemen pertama sebagai nilai minimum sementara

        for(int j = 0; j < asli.length; j++){ // Perulangan untuk mencari nilai maksimum dan minimum
            if(asli[j] > maksimum) { // Memeriksa apakah elemen array lebih besar dari nilai maksimum
                maksimum = asli[j]; // Mengubah nilai maksimum jika ditemukan nilai yang lebih besar
            }
            if(asli[j] < minimum) { // Memeriksa apakah elemen array lebih kecil dari nilai minimum
                minimum = asli[j]; // Mengubah nilai minimum jika ditemukan nilai yang lebih kecil
            }
        }

        System.out.println("Rata rata :"+rataRata); // Menampilkan hasil rata-rata
        System.out.println("Maksimum :"+maksimum); // Menampilkan nilai maksimum
        System.out.println("Minimum :"+minimum); // Menampilkan nilai minimum
    } // Akhir dari metode utama
} 