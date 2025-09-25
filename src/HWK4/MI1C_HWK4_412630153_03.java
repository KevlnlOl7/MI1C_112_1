package HWK4;

/*
 EX4: 讓使用者輸入三個整數，之後由小到大排序後印出。
input three numbers: 7 2 4 ---> 2 4 7
 */

import java.util.Scanner;
public class MI1C_HWK4_412630153_03 {
    public static void main (String[] args){
        Scanner cin = new Scanner(System.in);
        int a, b, c, d;
        a = cin.nextInt();
        b = cin.nextInt();
        c = cin.nextInt();
        if ( a > b ){
            d = a;
            a = b;
            b = d;
        }if (a > c){
            d = a;
            a = c;
            c = d;
        }if ( b > c ){
            d = b;
            b = c;
            c = d;
        }
            System.out.println(a+" "+b+" "+c);
    }
    
}
