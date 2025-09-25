/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
 *
 * @author USER
 */
// 產生一個整數陣列w[]，長度為x[]的三倍
        // 使用for-loop，將x[], y[], z[]陣列內容依序複製到w[]
        // 印出陣列w[]

        // 將w[]切成三等分，分別儲存於part1[], part2[], part3[]
        // 這三個陣列的長度分別為5, 5, 5
        // 印出這三個陣列
import java.util.*;
public class MI1C_24_01 {
    public static void main(String[] args) {
        int[] x = {10, 20, 30, 40, 50};
        int[] y = {60, 70, 80, 90, 100};
        int[] z = {110, 120, 130, 140, 150};
        int[] w = new int[x.length*3];
        for (int i = 0 ; i < x.length ; i++){
            w[i] = x[i];
            w[i+5] = y[i];
            w[i+10] = z[i];
        }
        System.out.println("w[] = "+Arrays.toString(w));
        int[] part1 = new int [5];
        int[] part2 = new int [5];
        int[] part3 = new int [5];
        for (int i = 0 ; i<x.length;i++){    
                part1[i] = w[i];
                part2[i] = w[i+5];
                part3[i]= w[i+10];
        }
        
        System.out.println("part1[i] = "+Arrays.toString(part1));
        System.out.println("part2[i] = "+Arrays.toString(part2));
        System.out.println("part3[i] = "+Arrays.toString(part3));
    }
}
