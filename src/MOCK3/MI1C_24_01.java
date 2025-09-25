/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MOCK3;

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_01 {
    public static void main(String[] args){
        int[] a = {12,21,33,44,53} ; 
        int[] b = {63,76,80,97,106} ; 
        int[] c = {115,122,131,147,150} ; 
        int[] d = new int[15];
        int[] left = new int [7];
        int[] right = new int [8];
        for (int i = 0 ; i<a.length;i++){
            d[i] = a[i];
            d[i+5] = b[i];
            d[i+10] = c[i];
            left[i] = d[i];
        }
        left[6] = d[6];
        left[5] = d[5];
        right[0] = d[7];
        right[1] = d[8];
        right[2] = d[9];
        right[3] = d[10];
        right[4] = d[11];
        right[5] = d[12];
        right[6] = d[13];
        right[7] = d[14];;
        System.out.println("d[] = "+Arrays.toString(d));
        System.out.println("left of d[] = "+Arrays.toString(left));
        System.out.println("right of d[] = "+Arrays.toString(right));
    }
}
