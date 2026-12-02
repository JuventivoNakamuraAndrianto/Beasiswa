/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul10;

/**
 *
 * @author JUVE
 */
public class Kotak { // Awal dari kelas kotak
  public static void main(String [] args) {
      int panjang,lebar,tinggi; // Deklarasi variabel panjang, lebar dan tinggi bertipe integer
      double volumeKotak; // Deklarasi variabel volome kotak bertipe double
      
      panjang = 10; // Masukan nilai panjang
      lebar = 15; // Masukan nilai lebar
      tinggi = 5; // Masukan nilai tinggi
      volumeKotak = panjang * lebar * tinggi; // rumus volume kotak
      
       System.out.println("volumeKotak dari panjang :"+panjang+" lebar :"+lebar+" "
       + "dan tinggi :"+tinggi+" adalah :"+volumeKotak);
       // Cetak hasil volume kotak
       
  }
    
}
