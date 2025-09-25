/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

import java.util.Scanner;
public class test1 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int n,i,j;
        System.out.print("Input n : ");
        n = cin.nextInt();
        for ( i=2;i<=n;i++){
            for ( j=2;j<=i;j++){
                if(i%j==0){
                    break;
                }
            }
            if(j>=i){
                System.out.println(i+" ");
            }
        }
    }

   
}
