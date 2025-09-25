/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK8;

/**
EX4: 已知a0= 1, an= 2*an-1+1, 宣告一陣列a[]，計算、儲存並印出a0~a10的值。
 */
import java.util.*;
public class MI1C_HWK8_412630153_01 {
    public static void main(String[] args){
        int[] a = new int[11];
        a[0]=1;
        System.out.println("Index\tValue");
        System.out.println("a[0]\t"+a[0]);
        for(int i =1;i<a.length;i++){
            a[i]=2*a[i-1]+1;//2的n次方-1
            System.out.println("a["+i+"]\t"+a[i]);//2的n次方-1
        }
        System.out.println("a[] = "+Arrays.toString(a));
    }
}
