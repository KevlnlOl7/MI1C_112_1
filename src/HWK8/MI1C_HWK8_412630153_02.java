/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK8;

/**
 EX: 利用陣列儲存同學分數，並進行統計。
 * (a)利用亂數設值，請模擬產生50位同學的分數(0~100)，並儲存於陣列score中
 * (b)承(a)，計算score[]陣列所儲存分數之平均值與標準差。
 * mean = 49.74, sd = 31.012
 */
import java.util.*;
public class MI1C_HWK8_412630153_02 {
    public static void main(String[] args){
        Random r = new Random(111);
        int[] a = new int [50];
        double mean, sum,sd;
        mean=sum=sd=0;
        for (int i = 0 ; i < a.length ; i++){
            a[i]=r.nextInt(101);
            sum += a[i]; 
        }
        mean = sum/a.length;
        sum = 0; // 這邊一定要歸零 不然會sum的值會接續下去
        for (int j = 0; j< a.length ; j++){
            sum += Math.pow(a[j]-mean,2);
        }
        System.out.println("a[] = "+Arrays.toString(a));
        sd = Math.sqrt(sum/a.length);
        System.out.printf("Mean = %.2f\nSD = %.4f\n",mean,sd);
    }
    
}
