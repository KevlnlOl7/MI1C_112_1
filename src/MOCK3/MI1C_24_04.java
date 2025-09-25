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
public class MI1C_24_04 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int[] cnt = new int[5];
        int max = -1 ; int min = 31;
        String a;
        a="g";
        System.out.print("Input grades : ");
        while (!a.equalsIgnoreCase("x")){
            a = cin.next();
            switch(a){
            case "A":
            cnt[0]++;
                break;
            case "a":
            cnt[0]++;
                break;
            case "B":
            cnt[1]++;
                break;
            case "b":
            cnt[1]++;
                break;
            case "C":
            cnt[2]++;
                break;
            case "c":
            cnt[2]++;
                break;
            case "D":
            cnt[3]++;
                break;
            case "d":
            cnt[3]++;
                break;
            case "E": 
            cnt[4]++;
                break;
            case "e":
            cnt[4]++;
                break;
            case "F":
                break;
            case "f":
                break;
            default:
        }
    }
        System.out.println("cnt[] = "+Arrays.toString(cnt));
        for(int x : cnt){
        if (max<x){
            max = x ;
        }if (min>x){
            min = x;
        }
            
        }
        for (int i = 0 ; i < cnt.length ; i++){
            switch(cnt[i]){
                
            }
        }
        System.out.println("Max in cnt[] is "+" "+max);
}
}
