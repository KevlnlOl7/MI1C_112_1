/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

public class test1 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int n ;
        System.out.print("Input N : ");
        n = cin.nextInt();
        boolean p ;
        for (int i = 2 ; i<=n ; i++){
            p = true;
            for (int j = 2 ; j<=i/2 ; j++){
                if (i%j==0){
                    p = false;
                }
            }
            if (p){
                System.out.println(i+" ");
            }
            
    }
    }
}
