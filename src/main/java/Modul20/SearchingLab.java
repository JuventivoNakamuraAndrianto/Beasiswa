/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul20;

/**
 *
 * @author JUVE
 */
public class SearchingLab {
    public static void main(String [] args) {
        
    }
    
    static int linearSearch(int[] data, int target) {
        int perbandingan = 0;
        for(int i = 0; i < data.length; i++) {
            perbandingan++;
            if (data[i] == target) return i;
        }
        return -1;
    }

    static int binarySearch(int[] data, int target) {
        int left = 0, right = data.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (data[mid] == target) return mid;
            if (data[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
     
    static int interpolationSearch(int[] data, int target) {
        int low = 0, high = data.length - 1;
        while (low <= high && target >= data[low] && target <= data[high]) {
            if (data[low] == data[high]) {
                
                if (data[low] == target) {
                    return low;
                } else {
                       return -1;
                }
            }
            int pos = low + (int)(((long)(target - data[low]) * (high-low) / (data[high] - data[low])));
            if (data[pos] == target) return pos;
            if (data[pos] < target) low = pos + 1;
            else high = pos - 1;
          }
        return -1;
    }



}


