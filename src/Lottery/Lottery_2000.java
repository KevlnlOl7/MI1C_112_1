/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lottery;

/**
 *
 * @author USER
 */
import java.util.*;
public class Lottery_2000 {
    public static void main(String[] args){
        Random r = new Random ();
        int[] num = new int [300000000] ;
        int[] cnt = new int [15];
        for (int i = 0 ; i<num.length ; i++){
            num[i] = 1+r.nextInt(15-1+1);
        }
        for (int i = 0 ; i <num.length ; i++){
            for (int j = 0 ; j < 15 ; j++){
                if (num[i]==j+1){
                    cnt[j]++;
                }
            }
        }
            for (int j = 0 ; j < 15 ; j++){
                cnt[j]=cnt[j]*100/num.length;
                }
            
        
        System.out.println(Arrays.toString(cnt));
    }
}
