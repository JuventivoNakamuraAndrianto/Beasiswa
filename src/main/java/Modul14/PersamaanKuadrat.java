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
public class PersamaanKuadrat { // Awal dari kelas PersamaanKuadrat
    public static void main(String[] args) {
        double a,b,c,D,x1,x2; // Deklarasi variabel a,b,c,D,x1,x2 bertipe double

        Scanner dataKuadrat = new Scanner(System.in); // Scanner menerima input dari keyboard
        do { // Perulangan do
           System.out.print("Koefisien x2(a) :"); // Tampilkan pesan Koefisien x2(a):
           a = dataKuadrat.nextDouble(); // Menyimpan input ke dalam variabel a
          }while(a==0); // Ulang jika nilai a sama dengan 0

           System.out.print("Koefisien x(b) :"); // Tampilkan pesan Koefisien x(b):
           b = dataKuadrat.nextDouble(); // Menyimpan input ke dalam variabel b

           System.out.print("Konstanta(c) :"); // Tampilkan pesan Konstanta(c):
           c = dataKuadrat.nextDouble(); // Menyimpan input ke dalam variabel c

        D = b * b - (4*a*c); // Hitung nilai diskriminan dengan rumus

         if(D < 0) { // Jika nilai diskriminan kurang dari 0
             System.out.println("Tidak mempunyai akar nyata atau real"); /* Tampilkan pesan tidak 
             mempunyai akar nyata atau real */
            }
            else if(D == 0) { // Jika nilai diskriminan sama dengan 0
                 x1 = -b/(2*a); // Hitung akar tunggal
                 System.out.println("Akarnya tunggal yakni :"+x1); // Tampilkan hasil akar tunggal
            }
            else { // Jika nilai diskriminan lebih dari 0
               x1 = (-b + Math.sqrt(D))/(2*a); // Hitung akar pertama
               x2 = (-b - Math.sqrt(D))/(2*a); // Hitung akar kedua
               System.out.println("Akar pertama :"+x1); // Tampilkan akar pertama
               System.out.println("Akar kedua :"+x2); // Tampilkan akar kedua
            }
    }
}