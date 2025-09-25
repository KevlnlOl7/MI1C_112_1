/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
 公倍數
 */
import java.util.*;
public class MI1C_24_05 {
    public static void main(String[] args){
        Random r = new Random(111);
        int[] score = new int[35];
        int failcnt = 0 ;
        System.out.println("score[] = ");
        for (int i = 0 ; i < score.length ; i++){
            score[i] = 20+r.nextInt(90-20+1);
            if (i%6==0 && i!=0){
                System.out.println("");
            }
            if (score[i]<60){
                failcnt++;
            }
            System.out.print(score[i]+" ");
        }
        int[] fail = new int [failcnt];
        int j = 0 ;
        for (int s : score){
            if (s<60){
                fail[j++]=s;
            }
        }
        System.out.println("");
        System.out.println("#fail = "+failcnt);
        System.out.println("fail[] = "+Arrays.toString(fail));
    }
}
