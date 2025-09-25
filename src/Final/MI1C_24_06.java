/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_06 {
    public static void main(String[] args){
        Random r = new Random(111);
        int times = 1000;
        int[] dice1 = new int [times];
        int[] dice2 = new int [times];
        int[] sum = new int[times] ;
        int[] cnt = new int[13];
        for (int i = 0 ; i <times ;i++){
            dice1[i] = 1+r.nextInt(6-1+1);
            dice2[i] = 1+r.nextInt(6-1+1);
            sum[i] = dice1[i]+dice2[i];
        }
        System.out.println("----- Roll the dices and count ----");
        for (int i = 0 ; i<10 ; i++){
            System.out.printf("(%d,%d)",dice1[i],dice2[i]);
        }
        System.out.println("");
        System.out.println("------ Part I ------- ");
        for (int i = 0 ; i < times ; i++){
            switch(sum[i]){
                case 2:
                    cnt[2]++;
                    break;
                case 3:
                    cnt[3]++;
                    break;
                case 4:
                    cnt[4]++;
                    break;
                case 5:
                    cnt[5]++;
                    break;
                case 6:
                    cnt[6]++;
                    break;
                case 7:
                    cnt[7]++;
                    break;
                case 8:
                    cnt[8]++;
                    break;
                case 9:
                    cnt[9]++;
                    break;
                case 10:
                    cnt[10]++;
                    break;
                case 11:
                    cnt[11]++;
                    break;
                case 12:
                    cnt[12]++;
                    break;
                default:
            }
            
        }
        for (int i = 2 ; i <13 ; i++){
            double rate=1;
            rate=(cnt[i]/1000.0)*100;    
            System.out.println(i+":"+cnt[i]+"("+(int)rate+"%)");
            }
        System.out.println("------ Part II -------");
        
    }
}
