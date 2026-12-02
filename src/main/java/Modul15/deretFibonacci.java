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
public class deretFibonacci { // Awal dari kelas deretFibonacci
    public static void main (String[] args) {

        int angka1 = 1,angka2 = 1,suku,total; /* Deklarasi variabel angka1 dan angka2 masing-masing
        bernilai 1, serta suku dan total bertipe integer */

        do {
           Scanner input = new Scanner(System.in); // Scanner untuk menerima input dari keyboard
           System.out.print("Masukan total nilai suku :"); /* Tampilkan pesan masukan total
           nilai suku */
           total = input.nextInt(); // Menyimpan input jumlah suku ke dalam variabel total
        } while(total <= 0); // Ulang selama nilai total kurang dari atau sama dengan 0

        for(int i = 1; i <= total; i++) { // Ulangi selama nilai i belum lebih dari total
            System.out.println(+angka1); // Tampilkan nilai angka1
            suku = angka1 + angka2; // Jumlahkan angka1 dan angka2 untuk mendapatkan suku berikutnya
            angka1 = angka2; // Mengganti nilai angka1 dengan nilai angka2
            angka2 = suku; // Mengganti nilai angka2 dengan hasil penjumlahan sebelumnya
        }
    }
}