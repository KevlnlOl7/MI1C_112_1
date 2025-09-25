/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK8;

/**
3. 模擬擲骰子，亂數種子111

(a) 亂數產生100次擲骰子的點數(1~6點)，並將其存於一個整數陣列points[]

(b) 印出points[]

(c) 統計points[]中1點,2點...,6點出現的次數，並將其印出。
points[]=[2, 3, 2, 6, 6, 5, 1, 3, 2, 4, 3, 1, 6, 3, 5, 6, 1, 3, 3, 4, 2, 6, 1, 2, 1, 2, 3, 4, 5, 4, 3, 4, 3, 5, 6, 1, 2, 2, 3, 1]
#cnt = 7, 8, 10, 5, 4, 6
 */
import java.util.*;
public class MI1C_HWK8_412630153_03 {
    public static void main(String[] args){
        int[] points = new int [100];
        int[] cnt = new int[6];
        Random r = new Random(111);
        for (int i = 0;i<points.length;i++){
            points[i] = 1+r.nextInt(6);
            switch(points[i]){
                case 1 -> cnt[0]++;
                case 2 -> cnt[1]++;
                case 3 -> cnt[2]++;
                case 4 -> cnt[3]++;
                case 5 -> cnt[4]++;
                case 6 -> cnt[5]++;
            }
        }
        System.out.println("a[] = "+Arrays.toString(points));
        System.out.println("cnt :\t 1   2   3   4   5   6 ");
        System.out.println("cnt[] = "+Arrays.toString(cnt)); 
        
    }
    private static void v2(){
        int[] points = new int [100];
        int[] cnt = new int[6];
        Random r = new Random(111);
        for (int i = 0;i<points.length;i++){
            points[i] = 1+r.nextInt(6);
            if (points[i]==1){
                cnt[0]++;
            }else if (points[i]==2){
                cnt[1]++;
            }else if (points[i]==3){
                cnt[2]++;
            }else if (points[i]==4){
                cnt[3]++;
            }else if (points[i]==5){
                cnt[4]++;
            }else if (points[i]==6){
                cnt[5]++;
            }
        }
        System.out.println("a[] = "+Arrays.toString(points));
        System.out.println("cnt :\t 1   2   3   4   5   6 ");
        System.out.println("cnt[] = "+Arrays.toString(cnt)); 
    }
    private static void v1(){
        int[] points = new int [100];
        int[] cnt = new int[6];
        Random r = new Random(111);
        for (int i = 0;i<points.length;i++){
            points[i] = 1+r.nextInt(6);
            switch(points[i]){
                case 1:
                    cnt[0]++;
                    break;
                case 2:
                    cnt[1]++;
                    break;
                case 3:
                    cnt[2]++;
                    break;
                case 4:
                    cnt[3]++;
                    break;
                case 5:
                    cnt[4]++;
                    break;
                case 6:
                    cnt[5]++;
                    break;
            }
        }
        System.out.println("a[] = "+Arrays.toString(points));
        System.out.println("cnt :\t 1   2   3   4   5   6 ");
        System.out.println("cnt[] = "+Arrays.toString(cnt));
    }
}
