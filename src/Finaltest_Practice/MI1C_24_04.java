/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
 // 宣告一個整數陣列gradesCount，用於計數各等第的數量
        // 使用switch-case結構來處理輸入的等第（A-E），忽略大小寫
        // 當輸入為'X'或'x'時結束輸入

        // 印出每個等第的計數
        // 找出並印出人數最多的等第
 */
import java.util.*;
public class MI1C_24_04 {
    public static void main(String[] args){
        Scanner cin  = new Scanner(System.in);
        int[] cnt = {0,0,0,0,0};
        System.out.print("Input grades : ");
        while(true){
            String x = cin.next();
            if (x.equalsIgnoreCase("x")){
                break;
            }
            switch(x){
                case "A":
                case "a":
                    cnt[0]++;
                    break;
                case "B":
                case "b":    
                    cnt[1]++;
                    break;
                case "C":
                case "c":
                    cnt[2]++;
                    break;
                case "D":
                case "d":
                    cnt[3]++;
                    break;
                case "e":
                case "E":
                    cnt[4]++;
                    break;
                default:
            }
            
            
        }
        int max = Integer.MIN_VALUE;
        int index = 0;
        for (int i = 0 ; i<cnt.length ; i++){
            if (cnt[i]>max){
                max = cnt[i];
                index = i;
            }
        }
        System.out.println(Arrays.toString(cnt));
        if (index ==0){
            System.out.println("Max in cnt[] is "+" 'A' : "+max);
        }else if (index ==1){
            System.out.println("Max in cnt[] is "+" 'B' : "+max);
        }else if (index ==2){
            System.out.println("Max in cnt[] is "+" 'C' : "+max);
        }else if (index ==3){
            System.out.println("Max in cnt[] is "+" 'D' : "+max);
        }else if (index ==4){
            System.out.println("Max in cnt[] is "+" 'E' : "+max);
        }
    }
}
