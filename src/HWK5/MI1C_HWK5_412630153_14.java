package HWK5;

/*
撰寫一程式計算n!，已知n!=1*2*3*...*n
n = 5
5! = 120
 */

import java.util.Scanner;
public class MI1C_HWK5_412630153_14 {
    public static void main (String[]args){
        Scanner cin = new Scanner(System.in);
        int n, fac;
        System.out.println("Input n : ");
        n = cin.nextInt();
        fac = 1; //紀錄n
        for (int i = 1; i<=n;i++){
            fac = fac*i;
        }
        System.out.print(n+"! = "+fac+"\n");
    }
    
}
