/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_05 {
    public static void main(String[] args){
        Random r = new Random(111);
        double[] a = new double [30];
        double sum = 0;
        System.out.println("=== randomly fill array and print it out ===");
        for (int i = 0 ; i<a.length ; i++){
            a[i] = (90-r.nextDouble(90-20+1));
            System.out.printf("[%d]%.1f ",i,a[i]);
            if(i%5==0&&i!=0){
                System.out.println(" ");
            }
            sum += a[i];
        }
        System.out.println("");
        System.out.println("=== find max,min and avg without min,max");
        double min = Integer.MAX_VALUE,max = Integer.MIN_VALUE;
        int MaxIndex = 0 , minIndex = 0;
        for (int i = 0 ; i < a.length ; i++){
            if (max<a[i]){
                max = a[i];
                MaxIndex = i;
            }if (min>a[i]){
                min = a[i];
                minIndex = i;
            }
            
        }
        sum=sum-max-min;
        System.out.printf("Max : [%d] %.1f\n",MaxIndex,max);
        System.out.printf("min : [%d] %.1f\n",minIndex,min);
        double avg=0;
        avg = sum/28;
        System.out.printf("avg = %.1f\n",avg);
        System.out.println("=== find std without min,max ====");
        for (int i = 0 ; i < a.length-2; i++){
            sum += Math.pow(a[i]-avg, 2);
        }
        sum = Math.sqrt(sum/a.length-2);
        System.out.printf("Std without min, max = %.1f\n",sum);
}
}
