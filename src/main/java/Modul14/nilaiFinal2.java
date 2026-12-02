/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
import java.util.Scanner;

/**
 *
 * @author JUVE
 */
public class nilaiFinal2 { // Awal dari kelas nilaiFinal2
    public static void main(String[] args) { 
     int uts1,uts2,uas; // Deklarasi variabel uts1, uts2, dan uas bertipe integer
     double nilaiTotal,nilaiFinal; // Deklarasi variabel nilaiTotal dan nilaiFinal bertipe double

     Scanner A = new Scanner(System.in); // Scanner untuk menerima input dari keyboard

     do { // do untuk memasukkan nilai UTS 1
         System.out.print("masukan nilai uts 1 :"); // Menampilkan pesan masukan nilai uts1:
         uts1 = A.nextInt(); // Menyimpan input ke dalam variabel uts1
       } while (uts1 < 0); // Ulang jika nilai uts1 kurang dari 0

     do { // do untuk memasukkan nilai UTS 2
         System.out.print("Masukan nilai uts 2 :"); // Menampilkan pesan Masukan nilai uts2:
         uts2 = A.nextInt(); // Menyimpan input ke dalam variabel uts2
       } while (uts2 < 0); // Ulang jika nilai uts2 kurang dari 0

     do { // do untuk memasukkan nilai UAS
         System.out.print("Masukan nilai uas :"); // Menampilkan pesan masukan nilai uas:
         uas = A.nextInt(); // Menyimpan input ke dalam variabel uas
       } while (uas < 0); // Ulang jika nilai uas kurang dari 0

     nilaiTotal = (0.30 * uts1) + (0.30 * uts2) + (0.40 * uas); // Menghitung nilai total 

     nilaiFinal = nilaiTotal; // Menyimpan nilai total ke dalam variabel nilaiFinal
       System.out.println("nilai final nya adalah:"+nilaiFinal); // Menampilkan hasil nilai final

     if (nilaiTotal >= 80) { // Jika nilai total lebih dari atau sama dengan 80
       System.out.println("Mendapatkan nilai A"); // Menampilkan nilai A
     }
       else if (nilaiTotal >= 65 && nilaiTotal < 80) { /* Jika nilai total lebih dari sama dengan 65
       dan kurang dari 80 */
       System.out.println("Mendapatkan nilai B"); // Menampilkan nilai B
       }
       else if (nilaiTotal >=55 && nilaiTotal <65){ /* Jika nilai total lebih dari sama dengan 55 
       dan kurang dari 65 */
       System.out.println("mendapatkan nilai C"); // Menampilkan nilai C
     }
       else if (nilaiTotal >=50 && nilaiTotal <55) { /* Jika nilai total lebih dari sama dengan 50 
       dan kurang dari 55 */
       System.out.println("Mendapatkan nilai D"); // Menampilkan nilai D
     } else { // Jika nilai total kurang dari 50
       System.out.println("Mendapatkan nilai E"); // Menampilkan nilai E
     }
    }
}