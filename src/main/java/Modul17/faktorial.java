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
public class faktorial { // Awal dari kelas faktorial
    public static void main(String[] args) { // Awal dari metode utama
        int n,r; // Deklarasi variabel n dan r bertipe integer
        int hasilFaktorial,kombinasiNr; // Deklarasi variabel hasilFaktorial dan kombinasiNr bertipe integer
        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard

        do { // Awal perulangan do-while
            System.out.print("Masukan nilai n :"); // Menampilkan pesan untuk memasukkan nilai n
            n = input.nextInt(); // Menyimpan input nilai n ke dalam variabel n
            System.out.print("Masukan nilai r :"); // Menampilkan pesan untuk memasukkan nilai r
            r = input.nextInt(); // Menyimpan input nilai r ke dalam variabel r
        } while(r > n); // Mengulang jika nilai r lebih besar dari n

        kombinasiNr = faktorial(n) / (faktorial(n-r) * faktorial(r)); // Menghitung kombinasi dengan memanggil metode faktorial
        System.out.println("Hasil kombinasi adalah :"+kombinasiNr); // Menampilkan hasil kombinasi
    } // Akhir dari metode utama

    static int faktorial(int m){ // Awal metode faktorial dengan parameter m dan nilai balikan integer
        int hasilFaktorial = 1; // Menetapkan nilai awal hasil faktorial menjadi 1
        if (m == 0) return 1; // Mengembalikan nilai 1 jika m sama dengan 0
        else { // Jika m tidak sama dengan 0
            for(int i = 1; i <= m; i++){ // Perulangan dari 1 sampai nilai m
                hasilFaktorial = hasilFaktorial * i; // Kalikan hasil faktorial dengan nilai i
            }
            return hasilFaktorial; // Mengembalikan hasil perhitungan faktorial
        }   
    } 
} 