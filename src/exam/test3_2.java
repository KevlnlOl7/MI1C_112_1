/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

import java.util.Scanner;
public class test3_2 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int i,j,n,k,ub,lb,sum;
        ub = lb = 1;
        sum = 0;
        System.out.print("Input n, k : ");
        n = cin.nextInt();
        k = cin.nextInt();
        for (i=n;i>k;i--){
            ub = ub*i;
        }for(j=n-k;j>0;j--){
                lb = lb*j;
            }
        sum = ub/lb;
        System.out.println("C("+n+","+k+") = "+sum);
    }
}
