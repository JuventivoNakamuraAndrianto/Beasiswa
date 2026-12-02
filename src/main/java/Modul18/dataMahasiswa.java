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
public class dataMahasiswa { // Awal dari kelas dataMahasiswa
    public static void main(String[] args) {
       int totalMahasiswa = 0; // Deklarasi jumlah mahasiswa
       String[] nama,nim; // Deklarasi array nama dan NIM
       double[] us1,us2,uas; // Deklarasi array nilai US1, US2, dan UAS
       double[] totalNilai; // Deklarasi array untuk menyimpan total nilai
       char[] finalNil; // Deklarasi array untuk menyimpan nilai final
       double tempDouble; // Variabel sementara untuk menukar data double
       String tempString; // Variabel sementara untuk menukar data String
       char tempChar; // Variabel sementara untuk menukar data char
       Scanner A = new Scanner(System.in); // Membuat objek Scanner untuk menerima input

        while(10 > totalMahasiswa){ // Mengulang selama jumlah mahasiswa kurang dari 10
             System.out.print("Masukan total mahasiswa :"); // Meminta input jumlah mahasiswa
             totalMahasiswa = A.nextInt(); // Membaca jumlah mahasiswa
             A.nextLine(); // Membersihkan sisa karakter enter
    }
       nama = new String[totalMahasiswa]; // Membuat array nama sesuai jumlah mahasiswa
       nim = new String[totalMahasiswa]; // Membuat array NIM sesuai jumlah mahasiswa
       us1 = new double[totalMahasiswa]; // Membuat array nilai US1
       us2 = new double[totalMahasiswa]; // Membuat array nilai US2
       uas = new double[totalMahasiswa]; // Membuat array nilai UAS
       totalNilai = new double[totalMahasiswa]; // Membuat array total nilai
       finalNil = new char[totalMahasiswa]; // Membuat array nilai final

       for(int i = 0; i < totalMahasiswa; i++) { // Perulangan untuk memasukkan nama dan NIM mahasiswa
           System.out.print("Masukan nama mahasiswa ke"+(i + 1)+ " : "); // Meminta input nama mahasiswa
           nama[i] = input(A); // Memasukkan nama ke dalam array nama

           System.out.print("Masukan nim mahasiswa ke"+(i + 1)+ " : "); // Meminta input NIM mahasiswa
           nim[i] = input(A); // Memasukkan NIM ke dalam array nim
       }
       for(int j = 0; j < totalMahasiswa; j++) { // Perulangan untuk memasukkan nilai mahasiswa
           System.out.print("Masukan nilai us1 mahasiswa ke"+(j + 1)+ " : "); // Meminta input nilai US1
           us1[j] = inputNilai(A); // Memasukkan nilai US1 ke dalam array us1

           System.out.print("Masukan nilai us 2 mahasiswa ke"+(j + 1)+ " : "); // Meminta input nilai US2
           us2[j] = inputNilai(A); // Memasukkan nilai US2 ke dalam array us2

           System.out.print("Masukan nilai uas mahasiswa ke"+(j + 1)+ " : "); // Meminta input nilai UAS
           uas[j] = inputNilai(A); // Memasukkan nilai UAS ke dalam array uas
           A.nextLine(); // Membersihkan sisa karakter enter
       }
      for(int k = 0; k < totalMahasiswa; k++) { // Perulangan untuk menghitung total nilai setiap mahasiswa
          totalNilai[k] = total(us1[k],us2[k],uas[k]); // Menghitung total nilai menggunakan method total
          System.out.println("Total nilai mahasiswa ke"+(k+1)+ " : "+totalNilai[k]); // Menampilkan total nilai
      } 
      for(int L = 0; L < totalMahasiswa; L++) { // Perulangan untuk menentukan nilai final setiap mahasiswa
          finalNil[L] = tipe(totalNilai[L]); // Menentukan nilai final menggunakan method tipe
          System.out.println("Final :"+finalNil[L]); // Menampilkan nilai final
      }
        System.out.println(" "); // Memberikan baris kosong
        System.out.println("Daftar Nilai Mahasiswa TI USD"); // Menampilkan judul daftar nilai
        System.out.println(" "); // Memberikan baris kosong

      System.out.printf("%-5s %-12s %-14s %-8s %-5s %-5s %-5s %-5s%n", "No.", "NIM", "Nama", "us1","us2","uas","Total","Final"); // Menampilkan judul kolom tabel
         for(int i = 0; i < totalMahasiswa; i++){ // Perulangan untuk menampilkan seluruh data mahasiswa
            System.out.printf("%-5d %-12s %-14s %-8.2f %-5.2f %-5.2f %-5.2f %-5c%n",
            i + 1, nim[i], nama[i], us1[i], us2[i], uas[i], totalNilai[i], finalNil[i]); // Menampilkan data mahasiswa dalam bentuk tabel
         }
         for(int i = 0; i < totalMahasiswa; i++) { // Perulangan luar bubble sort
             for(int j = 0; j < totalMahasiswa - 1 - i; j++) { // Perulangan dalam untuk membandingkan total nilai
                 if(totalNilai[j] < totalNilai[j + 1]) { // Memeriksa apakah nilai saat ini lebih kecil dari nilai berikutnya
                 tempDouble = totalNilai[j]; // Menyimpan total nilai sementara
                 totalNilai[j] = totalNilai[j + 1]; // Menukar total nilai dengan nilai berikutnya
                 totalNilai[j + 1] = tempDouble; // Memindahkan nilai sementara ke posisi berikutnya

                 tempString = nim[j]; // Menyimpan NIM sementara
                 nim[j] = nim[j+1]; // Menukar NIM dengan NIM berikutnya
                 nim[j + 1] = tempString; // Memindahkan NIM sementara ke posisi berikutnya

                 tempString = nama[j]; // Menyimpan nama sementara
                 nama[j] = nama[j+1]; // Menukar nama dengan nama berikutnya
                 nama[j +1] = tempString; // Memindahkan nama sementara ke posisi berikutnya

                 tempDouble = us1[j]; // Menyimpan nilai US1 sementara
                 us1[j] = us1[j + 1]; // Menukar nilai US1 dengan nilai berikutnya
                 us1[j + 1] = tempDouble; // Memindahkan nilai US1 sementara ke posisi berikutnya

                 tempDouble = us2[j]; // Menyimpan nilai US2 sementara
                 us2[j] = us2[j + 1]; // Menukar nilai US2 dengan nilai berikutnya
                 us2[j + 1] = tempDouble; // Memindahkan nilai US2 sementara ke posisi berikutnya

                 tempDouble = uas[j]; // Menyimpan nilai UAS sementara
                 uas[j] = uas[j + 1]; // Menukar nilai UAS dengan nilai berikutnya
                 uas[j + 1] = tempDouble; // Memindahkan nilai UAS sementara ke posisi berikutnya

                 tempChar = finalNil[j]; // Menyimpan nilai final sementara
                 finalNil[j] = finalNil[j + 1]; // Menukar nilai final dengan nilai berikutnya
                 finalNil[j + 1] = tempChar; // Memindahkan nilai final sementara ke posisi berikutnya
              }
          }
         }  
        System.out.println(" "); // Memberikan baris kosong
        System.out.println("Daftar Nilai Mahasiswa TI USD Urut Terbaik"); // Menampilkan judul daftar nilai yang sudah diurutkan
        System.out.println(" "); // Memberikan baris kosong

      System.out.printf("%-5s %-12s %-14s %-8s %-5s %-5s %-5s %-5s%n", "No.", "NIM", "Nama", "us1","us2","uas","Total","Final"); // Menampilkan judul kolom tabel
         for(int i = 0; i < totalMahasiswa; i++){ // Perulangan untuk menampilkan data mahasiswa setelah diurutkan
            System.out.printf("%-5d %-12s %-14s %-8.2f %-5.2f %-5.2f %-5.2f %-5c%n",
            i + 1, nim[i], nama[i], us1[i], us2[i], uas[i], totalNilai[i], finalNil[i]); // Menampilkan data mahasiswa yang sudah diurutkan
         }
    }

    static String input(Scanner A) { // Method untuk menerima input berupa String
        String masuk; // Deklarasi variabel untuk menampung input
        masuk = A.nextLine(); // Membaca input berupa teks
        return masuk; // Mengembalikan nilai masuk
    }

    static double inputNilai(Scanner A) { // Method untuk menerima input berupa double
        double masuk; // Deklarasi variabel untuk menampung input
        masuk = A.nextDouble(); // Membaca input berupa angka
        return masuk; // Mengembalikan nilai masuk
    }

    static double total(double us1, double us2, double uas) { // Method untuk menghitung total nilai
        double nilai; // Deklarasi variabel hasil perhitungan
        nilai = (us1 * 0.30) + (us2 * 0.30) + (uas * 0.40); // Menghitung total nilai berdasarkan bobot
        return nilai; // Mengembalikan hasil perhitungan
    }

    static char tipe(double nilai) { // Method untuk menentukan nilai final
        char data; // Deklarasi variabel untuk menyimpan nilai final
        if (nilai >= 80 && nilai <= 100) { // Memeriksa apakah nilai berada pada rentang 80 sampai 100
            data = 'A'; // Memberikan nilai A
        }
         else if (nilai >= 65 && nilai < 80) { // Memeriksa apakah nilai berada pada rentang 65 sampai kurang dari 80
             data = 'B'; // Memberikan nilai B
         }
         else if (nilai >= 55 && nilai < 65) { // Memeriksa apakah nilai berada pada rentang 55 sampai kurang dari 65
             data = 'C'; // Memberikan nilai C
         }
         else if (nilai >= 45 && nilai < 55) { // Memeriksa apakah nilai berada pada rentang 45 sampai kurang dari 55
             data = 'D'; // Memberikan nilai D
         } else {
             data = 'E'; // Memberikan nilai E jika tidak memenuhi kondisi sebelumnya
         }
        return data; // Mengembalikan nilai final
    }
}