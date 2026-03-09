/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.method;

import java.util.Scanner;

/*
oleh: 2405963 Aura Putri Kireina
 */
public class soalDua {
    static int banyakGanjil(int a, int b) {
        int banyak = 0;
        for (int i = a; i <= b; i++) {
            if (i % 2 != 0) {
                banyak++;
            }
        }
        return banyak;
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); 
        
        System.out.print("Batas awal: ");
        int a = in.nextInt();
        
        System.out.print("Batas akhir: ");
        int b = in.nextInt();
        
        System.out.println("Banyak bilangan ganjil dari "+a+" hingga "+b+" adalah "+banyakGanjil(a, b));
    }
}
