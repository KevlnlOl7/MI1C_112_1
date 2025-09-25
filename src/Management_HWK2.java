/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.*;
public class Management_HWK2 {
    public static void main(String[] args){
        Random r = new Random();
        double totala,totalb,suma,sumb,meana,meanb;
        suma = sumb = meana = meanb = 0;
        int[] a = new int[832];
        int[] b = new int[302];
        double[] avga = new double[30000];
        double[] avgb = new double[30000];
        for (int i =0;i<avga.length;i++){
            totala = 0;
            totalb = 0;
            for(int j=0;j<a.length;j++){
               a[j]=100+r.nextInt(100);
                totala += a[j];
                if(j<b.length){
               b[j]=200+r.nextInt(201);
               totalb += b[j];
                }
            }
            avga[i]=(int)totala/a.length;
            avgb[i]=(int)totalb/b.length;
            suma += avga[i];
            sumb += avgb[i];
        }
        meana = suma/avga.length;
        meanb = sumb/avgb.length;
        System.out.println("a[] = "+Arrays.toString(a));
        System.out.println("avga[] = "+Arrays.toString(avga));
        System.out.println("b[] = "+Arrays.toString(b));
        System.out.println("avgb[] = "+Arrays.toString(avgb));
        System.out.println("Mean of a = "+meana);
        System.out.println("Mean of b = "+meanb);
    }
}


