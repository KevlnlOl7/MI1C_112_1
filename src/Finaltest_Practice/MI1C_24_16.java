/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
 *
 * 假設要用x的y次方@author USER
 */
import java.util.*;
public class MI1C_24_16 {
    public static void main(String[] args){
        int[] x = {5,2,4,3,1};
        int temp;
        boolean swap = true;
        for (int j = 0 ; j<x.length-1;j++){
            
        for (int i = 0 ; i<x.length-1;i++){
            if (x[i]>x[i+1]){
                temp = x[i];
                x[i] = x[i+1];
                x[i+1] = temp;
                swap = false;
            }
        }
        
    }
        System.out.println(Arrays.toString(x));
}
}