/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;


/**
 *
 * @author JUVE
 */
public class SortingLab {
    public static void main(String[] args){
    int[] data = {1, 2, 4, 3, 5};

    int[] a = data.clone();
    int[] b = data.clone();
    int[] c = data.clone();

    bubbleSort(a);
    selectionSort(b);
    insertionSort(c);

   }

    static void bubbleSort(int[] data) {
        int n = data.length;
        System.out.println("Bubble Sort :");
        int comparison = 0;
        int swap = 0;

         for (int i = 0; i < n - 1; i++) { // Mengatur jumlah pass
            boolean swapped = false; // Menandai apakah terjadi pertukaran
            for (int j = 0; j < n - 1 - i; j++) { // Mengatur posisi data yang dibandingkan
                comparison++; // Menghitung jumlah perbandingan
                if (data[j] > data[j + 1]) {
                    int temp = data[j]; // Menyimpan data sementara
                    data[j] = data[j + 1]; // Memindahkan data yang lebih kecil ke kiri
                    data[j + 1] = temp; // Memindahkan data sementara ke kanan
                    swapped = true; // Menandai bahwa pertukaran terjadi
                    swap++; // Menghitung jumlah pertukaran
                }
            }
            System.out.println("Pass"+(i + 1)+ ":");
            printArray(data);
            System.out.println("Comparison :"+comparison);
            System.out.println("Swap :"+swap);
            System.out.println();
            if (!swapped) break; // Menghentikan loop jika tidak ada pertukaran
        }
    }

    static void selectionSort(int[] data) {
        int n = data.length;
        System.out.println();
        System.out.println("Selection Sort :");
        int comparison = 0;
        int swap = 0;

        for(int i = 0; i < n - 1; i++) { // Mengatur posisi data yang akan diisi nilai terkecil
            int minIndex = i; // Menyimpan indeks nilai terkecil sementara
            for (int j = i + 1; j < n; j++) { // Mencari nilai terkecil dari sisa data
                comparison++; // Menghitung jumlah perbandingan
                if(data[j] < data[minIndex]) {
                    minIndex = j; // Memperbarui indeks nilai terkecil
                }
            }
            if(minIndex != i) { // Memeriksa apakah posisi nilai terkecil berbeda
                int temp = data[i]; // Menyimpan data sementara
                data[i] = data[minIndex]; // Memindahkan nilai terkecil ke posisi yang tepat
                data[minIndex] = temp; // Memindahkan data sementara ke posisi sebelumnya
                swap++; // Menghitung jumlah pertukaran
            }
            System.out.println("Pass"+(i + 1)+ ":");
            printArray(data);
            System.out.println("Comparison :"+comparison);
            System.out.println("Swap :"+swap);
            System.out.println();
        }
    }

    static void insertionSort(int[] data) {
        System.out.println();
        System.out.println("Insertion Sort :");
        int comparison = 0;
        int shift = 0;

        for(int i = 1; i < data.length; i++) { // Mengatur posisi data yang akan disisipkan
            int key = data[i]; // Menyimpan nilai yang akan disisipkan
            int j = i - 1; // Menunjuk posisi data sebelum key
            while(j >= 0 && data[j] > key) { // Membandingkan key dengan data sebelumnya
                comparison++; // Menghitung jumlah perbandingan
                data[j + 1] = data[j]; // Menggeser data ke kanan
                j--; // Bergerak ke posisi sebelumnya
                shift++; // Menghitung jumlah pergeseran
            }
            if (j >= 0) {
               comparison++; // Menghitung perbandingan terakhir yang tidak memenuhi kondisi
            } 
            data[j + 1] = key; // Menyisipkan key ke posisi yang tepat
            System.out.println("Pass"+ i + ":");
            printArray(data);
            System.out.println("Comparison :"+comparison);
            System.out.println("Shift :"+shift);
            System.out.println();
        }
    }

    static void printArray(int[] data ) {
        for(int i = 0; i < data.length ; i++) { // Mengakses setiap elemen array
        System.out.print(data[i]+ ",");
        }
        System.out.println();
    }
}