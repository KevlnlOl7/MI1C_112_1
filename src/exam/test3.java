/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

import java.util.Scanner;
public class test3 {
    
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int n,k,ub,lb,sum;
        ub=lb=sum=1;
        System.out.print("Input n, k : ");
        n = cin.nextInt();
        k = cin.nextInt();
        for (int i = n;i>k;i--){
            ub*=i;
        }for (int j = n-k;j>0;j--){
            lb*=j;
        }
        sum=ub/lb;
        System.out.println("C("+n+","+k+") = "+sum);
    }
}
