/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;


/**
 *
 * @author JUVE
 */
public class stopWatch { // Awal dari kelas stopWatch
    public static void main(String[] args) {

        int jam,menit,detik; // Deklarasi variabel jam, menit, dan detik bertipe integer

        for(jam = 1; jam <= 12 ; jam++) { // Ulangi selama nilai jam belum lebih dari 12
           for(menit = 1; menit <= 60; menit++) { // Ulangi selama nilai menit belum lebih dari 60
               System.out.print("Detik :"); // Tampilkan detik:
               for(detik = 1; detik <= 60; detik++) { /* Ulangi selama nilai detik belum 
               lebih dari 60 */
                  System.out.print(+detik+" "); // Tampilkan nilai detik
              }
               System.out.println(" "); // Pindah ke baris berikutnya
               System.out.println("menit: " +menit); // Tampilkan nilai menit
           }
            System.out.println("jam: "+jam); // Tampilkan nilai jam
        }
    }
}