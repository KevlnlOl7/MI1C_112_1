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
public class MI1C_24_02 {
    public static void main(String[] args) {
        Random r = new Random(111);
        int[] score = new int [35];
        int cnt = 0;
        int temp=0;
        int[] fail = new int [100];
        System.out.println("score[] = ");
        for (int i = 0 ; i < score.length ; i++){
            score[i] = r.nextInt(70)+20;
            if (i%6==0 && i!=0){
                System.out.println("");
            }
            System.out.print(score[i]+" "); 
            if (score[i]<60){
                cnt++;
                temp = score[i];
                fail[i] = temp;
            }else{
                score[i] = score[i];
            }
        }
        System.out.println("");
        System.out.println("#fail = "+cnt);
        System.out.print("fail [] = ");
        for (int i = 0 ; i<score.length;i++){
            if(fail[i]!=0){
                System.out.print(fail[i]+" ");
            }
        }
        System.out.println("");
        
    }
}
