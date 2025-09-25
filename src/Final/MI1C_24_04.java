/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_04 {
    public static void main(String[] args){
        int[] a = {22, 32, 55, 57, 49, 43};
        int[] b = {49, 85, 64, 78, 85, 59};
        int temp;
    
        for (int i = a.length-1 ; i>0;i--){
            for (int j = 0 ; j < i ; j++){
                if (a[i]>b[i]){
                    temp = a[i];
                    a[i] = b[i];
                    b[i] = temp;
                }
            }
        }
        System.out.println("a[i] = "+ Arrays.toString(a)+"\nb[i] = "+Arrays.toString(b));
        int[] c = new int [a.length*5];
        for (int i = 0 ; i<a.length ; i++){
            c[i] = a[i];
            c[i+6] = a[i];
            c[i+12] = b[i];
            c[i+18] = b[i];
            c[i+24] = b[i];
        }
        System.out.println("c[i] = "+Arrays.toString(c));
    }
}
