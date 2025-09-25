/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK9;

/**
 * EX2: 盢皚a[]籔b[]ず甧は纗皚いぇず甧[膀娄]: が传皚いじ? a[x] 籔a[y] 
 * int[] a={3, 5, 7, 9} , b={4, 7, 8, 9, 15, 13, 22} ; // a[]: じ计案计, じ计
 3.
a[]=[9, 7, 5, 3]
b[]=[22, 13, 15, 9, 8, 7, 4]
 */
import java.util.*;
public class MI1C_HWK9_412630153_03 {
    public static void main(String[] args){
        int[] a = {3, 5, 7, 9};
        int[] b = {4, 7, 8, 9, 15, 13, 22};
        int temp;
        temp = 0;
        for (int i = 0;i<a.length/2;i++){ //跌皚纗じ秖/2
            temp = a[i];
            a[i] = a[a.length-i-1];
            a[a.length-i-1] = temp;
        }    
        for (int i =0;i<b.length/2;i++){
            temp = b[i];
            b[i] = b[b.length-i-1];
            b[b.length-i-1] = temp;
        }
        System.out.println("a[] = "+Arrays.toString(a));
        System.out.println("b[] = "+Arrays.toString(b));
    }
}
