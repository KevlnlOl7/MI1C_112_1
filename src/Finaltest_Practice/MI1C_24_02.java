/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
 // 宣告一個陣列numbers[]，可儲存40個整數
        // 使用亂數填入[10,100]範圍的分數並印出，每列顯示5個數字

        // 計算並印出numbers[]中大於等於60的數量
        // 將這些數字儲存在新陣列passed[]中，並印出
 */
import java.util.*;
public class MI1C_24_02 {
    public static void main(String[] args){
        int[] numbers = new int[40];
        Random r = new Random(111);
        int pass = 0 ;
        int temp =0 ;
        for (int i = 0 ; i< numbers.length ; i++){
            numbers[i] = 10+r.nextInt(100-10+1);
            if (i%5==0 && i!=0){
                System.out.println("");
            }
            System.out.print(numbers[i]+" ");
            if (numbers[i]>59){
                pass++;
            }
        }
            int[] passed = new int [pass];
        for (int score : numbers){
            if (score>59)
            passed[temp++]=score;
            }
        
        
        
        System.out.println("");
        System.out.println("#passed = "+pass);
        System.out.println("passed[] = "+Arrays.toString(passed));
     }
}
