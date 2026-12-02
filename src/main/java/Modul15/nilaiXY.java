/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */
public class nilaiXY { // Awal dari kelas nilaiXY
    public static void main(String[] args) {

        double a ,b ,c,x,y; // Deklarasi variabel a, b, c, x, dan y bertipe double
        double diskriminan, akar1, akar2, akarKecil, akarBesar; /* Deklarasi variabel diskriminan,
        akar1,akar2,akarKecil,akarBesar bertipe double */ 

        Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard

        System.out.print("Masukan nilai A :"); // Tampilkan pesan Masukan nilai A:
        a = input.nextDouble(); // Simpan input nilai A ke dalam variabel a

        System.out.print("Masukan nilai B :"); // Tampilkan pesan Masukan nilai B:
        b = input.nextDouble(); // Simpan input nilai B ke dalam variabel b

        System.out.print("Masukan nilai c :"); // Tampilkan pesan Masukan nilai C:
        c = input.nextDouble(); // Simpan input nilai C ke dalam variabel c

        diskriminan = (b * b) - 4 * a * c; // Menghitung nilai diskriminan
        System.out.println("Hasil diskriminan nya adalah :"+diskriminan); /* Tampilkan pesan hasil
        diskriminan nya adalah: */

        if (diskriminan > 0) { // Jika nilai diskriminan lebih dari 0
            akar1 = (-b + Math.sqrt(diskriminan)) / (2 * a); // Menghitung akar pertama 
            System.out.println("Akar1 :"+akar1); // Tampilkan hasil akar pertama

            akar2 = (-b - Math.sqrt(diskriminan)) / (2 * a); // Menghitung akar kedua 
            System.out.println("Akar2 :"+akar2); // Tampilkan hasil akar kedua

            if (akar1 > akar2) { // Jika akar pertama lebih besar dari akar kedua
                akarBesar = akar1; // Tetapkan akar pertama sebagai akar terbesar
                akarKecil = akar2; // Tetapkan akar kedua sebagai akar terkecil
            } else { // Jika akar pertama tidak lebih besar dari akar kedua
                akarBesar = akar2; // Tetapkan akar kedua sebagai akar terbesar
                akarKecil = akar1; // Tetapkan akar pertama sebagai akar terkecil
            }

            for(x = akarKecil; x <= akarBesar; x = x + 0.25) { /* Ulang dari akar terkecil sampai
                akar terbesar dengan kenaikan 0,25 */
                y = (a * x * x) + (b * x) + c; // Menghitung nilai y 
                System.out.println("Nilai x adalah :"+x); // Tampilkan nilai x
                System.out.println("Nilai y adalah :"+y); // Tampilkan nilai y
            }
        }
    }
}