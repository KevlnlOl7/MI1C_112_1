/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_09 {
    public static void main(String[] args){      
    Scanner cin = new Scanner(System.in);
        int[] cnt = {0,0,0,0,0};
    while(true){
        String x = cin.next();
        if (x.equalsIgnoreCase("x")){
            break;
        }
        switch(x){
            case"A","a":
                cnt[0]++;
                break;
            case"B","b":
                cnt[1]++;
                break;
            case"C","c":
                cnt[2]++;
                break;
            case"D","d":
                cnt[3]++;
                break;
            case"E","e":
                cnt[4]++;
                break;
            default:
                
        }
        
        
}
    System.out.println(Arrays.toString(cnt));
    int max = Integer.MIN_VALUE;
    int index = 0;
    for (int i = 0 ; i <cnt.length ;i++){
        if (cnt[i]>max){
            max = cnt[i];
            index = i;
        }
    }
    switch(index){
        case 0:
            System.out.println("Max in cnt[] is A : "+cnt[0]);
            break;
        case 1:
            System.out.println("Max in cnt[] is B : "+cnt[1]);
            break;
        case 2:
            System.out.println("Max in cnt[] is C : "+cnt[2]);
            break;
        case 3:
            System.out.println("Max in cnt[] is D : "+cnt[3]);
            break;
        case 4:
            System.out.println("Max in cnt[] is E : "+cnt[4]);
            break;    
    }
}
}
