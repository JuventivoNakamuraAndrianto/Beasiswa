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
public class luasSegitiga { // Awal dari kelas luasSegitiga
    public static void main(String[] args) { // Awal dari metode utama
        int x1,y1,x2,y2,x3,y3; // Deklarasi variabel koordinat titik x dan y bertipe integer
        double sisiA,sisiB,sisiC,keliling,luas; // Deklarasi variabel sisi, keliling, dan luas bertipe double

        x1 = bacaTitik("x1 :"); // Memanggil metode bacaTitik untuk menerima input koordinat x1
        x2 = bacaTitik("x2 :"); // Memanggil metode bacaTitik untuk menerima input koordinat x2
        x3 = bacaTitik("x3 :"); // Memanggil metode bacaTitik untuk menerima input koordinat x3
        y1 = bacaTitik("y1 :"); // Memanggil metode bacaTitik untuk menerima input koordinat y1
        y2 = bacaTitik("y2 :"); // Memanggil metode bacaTitik untuk menerima input koordinat y2
        y3 = bacaTitik("y3 :"); // Memanggil metode bacaTitik untuk menerima input koordinat y3

        sisiA = hitungJarak(x1,x2,y1,y2); // Menghitung panjang sisi A dari titik 1 dan titik 2
        sisiB = hitungJarak(x2,x3,y2,y3); // Menghitung panjang sisi B dari titik 2 dan titik 3
        sisiC = hitungJarak(x1,x3,y1,y3); // Menghitung panjang sisi C dari titik 1 dan titik 3

        keliling = hitungKeliling(sisiA, sisiB, sisiC); // Memanggil metode hitungKeliling untuk menghitung keliling segitiga
        luas = hitungLuas(keliling,sisiA,sisiB,sisiC); // Memanggil metode hitungLuas untuk menghitung luas segitiga
        System.out.println("keliling ="+keliling); // Menampilkan hasil keliling segitiga
        System.out.println("Luas ="+luas); // Menampilkan hasil luas segitiga
    } // Akhir dari metode utama

    static int bacaTitik(String kata){ // Awal metode bacaTitik dengan parameter kata dan nilai balikan integer
        int input; // Deklarasi variabel input bertipe integer
        Scanner A = new Scanner(System.in); // Scanner untuk menerima input dari keyboard
        System.out.print(kata); // Menampilkan pesan sesuai parameter kata
        input = A.nextInt(); // Simpan input ke dalam variabel input
        return input; // Mengembalikan nilai input
    } // Akhir dari metode bacaTitik

    static double hitungJarak(int x1,int x2, int y1, int y2) { // Awal metode hitungJarak untuk menghitung jarak dua titik
        double selisihX = x2 - x1; // Menghitung selisih koordinat x
        double selisihY = y2 - y1; // Menghitung selisih koordinat y
        double jarak = Math.sqrt((selisihX * selisihX) + (selisihY * selisihY)); // Menghitung jarak menggunakan rumus Pythagoras
        return jarak; // Mengembalikan hasil jarak
    } // Akhir dari metode hitungJarak

    static double hitungKeliling(double sisiA, double sisiB, double sisiC) { // Awal metode hitungKeliling
        double keliling = sisiA + sisiB + sisiC; // Menghitung keliling dengan menjumlahkan ketiga sisi
        return keliling; // Mengembalikan hasil keliling
    } // Akhir dari metode hitungKeliling

    static double hitungLuas(double keliling , double sisiA , double sisiB, double sisiC ) { // Awal metode hitungLuas
        double setKeliling = keliling / 2; // Menghitung setengah keliling segitiga
        double luas = Math.sqrt(setKeliling * (setKeliling - sisiA) * (setKeliling - sisiB) *(setKeliling - sisiC)); /* Menghitung 
        luas menggunakan rumus Heron */
        return luas; // Mengembalikan hasil luas
    } // Akhir dari metode hitungLuas
} 