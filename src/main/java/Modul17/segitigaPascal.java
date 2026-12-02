/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul17;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */
public class segitigaPascal { // Awal dari kelas segitigaPascal
    public static void main(String[] args) { // Awal dari metode utama
        int n,r; // Deklarasi variabel n dan r bertipe integer
        double hasilFaktorial; // Deklarasi variabel hasilFaktorial bertipe double
        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard

        System.out.print("Masukan nilai n :"); // Menampilkan pesan untuk memasukkan nilai n
        n = input.nextInt(); // Simpan input nilai n ke dalam variabel n

        for(int j = 0; j <= n; j++){ // Perulangan untuk nentuin baris segitiga Pascal
            for(int i = 0; i < n-j; i++){ // Perulangan untuk memberikan spasi sebelum angka
                System.out.print(" "); // Menampilkan spasi
            }
            for(int i = 0; i <= j; i++) { // Perulangan untuk menampilkan angka pada setiap baris
                System.out.print(kombinasi(j,i)); // Menampilkan hasil kombinasi dari j dan i
                System.out.print(" "); // Memberikan jarak antar angka
            }
            System.out.println(); // Pindah ke baris berikutnya
        }
    } 

    static int kombinasi(int n, int r) { // Awal metode kombinasi dengan parameter n dan r
        int hasil; // Deklarasi variabel hasil bertipe integer
        hasil = faktorial(n) / (faktorial(n-r) * faktorial(r)); // Hitung kombinasi menggunakan metode faktorial
        return hasil; // Mengembalikan hasil kombinasi
    } // Akhir dari metode kombinasi

    static int faktorial(int m) { // Awal metode faktorial dengan parameter m
        int hasilFaktorial = 1; // Menetapkan nilai awal hasil faktorial menjadi 1
        if(m == 0) return 1; // Mengembalikan nilai 1 jika m sama dengan 0
        else { // Jika m tidak sama dengan 0
            for(int i = 1; i <= m; i++) { // Perulangan dari 1 sampai nilai m
                hasilFaktorial = hasilFaktorial * i; // Mengalikan hasil faktorial dengan nilai i
            }
            return hasilFaktorial; // Mengembalikan hasil perhitungan faktorial
        }
    } 
} 