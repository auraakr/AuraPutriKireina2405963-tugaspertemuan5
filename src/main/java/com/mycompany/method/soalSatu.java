/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.method;

import java.util.Scanner;

/*
oleh: 2405963 Aura Putri Kireina
 */
public class soalSatu {
    static int penjumlahan(int n) {
        int jumlah = 0;
        for (int i = 1; i <= n; i++) {
            if (i != n) {
                System.out.print(i+"+");
            } else {
                System.out.print(i);
            }
            jumlah += i;
        }
        return jumlah;
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in); 
        
        System.out.print("N=");
        int n = in.nextInt();
        
        System.out.println(" = "+penjumlahan(n));
    }
}
