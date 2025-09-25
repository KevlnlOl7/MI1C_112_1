/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK9;

/**
 * EX1: 修改範例程式，找出a[]中的最小值，並以如下格式印出。(假設a[8]=12為最小值)[8] 12 (min) 5. 
 * [12] 0 (min)
 *
 */
import java.util.*;

public class MI1C_HWK9_412630153_05 {

    public static void main(String[] args) {
        Random r = new Random(111);
        Scanner cin = new Scanner(System.in);
        int min = 101;
        int index = 0;
        int[] a = new int[50];
        for (int i = 0; i < a.length; i++) {
            a[i] = r.nextInt(101);
            if (min > a[i]) {
                min = a[i];
                index = i;
            }
        }
        System.out.println("["+index+"] "+min+" (min)");
    }
}
