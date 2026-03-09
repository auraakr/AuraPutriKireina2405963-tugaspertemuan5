/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.method;

/**
 *
 * @author HP
 */
public class Method {  
/*    
      penulisan nama fungsi menggunakan camelCase
      method prosedur (void dan tidak perlu nilai kembalian atau return sesuatu)
*/
    static void tampilkanNamaUsia(String nama, int usia) {
        System.out.println("Nama: "+nama+", Usia: "+usia);
    }
    
//    method fungsi tipe data int
    static int penjumlahan(int a, int b) {
        return a+b;
    }
    
//    method fungsi tipe data float
    static float pembagian(float c, float d) {
        return c/d;
    }
    
    static int sum(int k) {
        if (k > 0) {
            return k + sum(k-1);
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
//        System.out.println("Hello World!");
        tampilkanNamaUsia("Harry Potter", 16);
        int jumlah = penjumlahan(3,5);
        float bagi = pembagian(10,3);
        int result = sum(10);
        
        System.out.println("hasil jumlah = "+jumlah);
        System.out.println("hasil bagi = "+bagi);
        System.out.println(result);
    }
}
