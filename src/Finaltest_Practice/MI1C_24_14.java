/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_14 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        System.out.print("Input 2 Integers : ");
        int x1 = cin.nextInt();
        int x2 = cin.nextInt();
        int temp;
        int gcd = 0,lcm=0;
        if (x1>x2){
            temp = x1;
            x1 = x2;
            x2 = temp;
        }
        for (int i = x1 ; i <=x2 ; i++ ){
            if (x1%i==0 && x2%i==0){
                gcd = i ;
            }
        }
        lcm = (x1*x2)/gcd;
        System.out.println("gcd = "+gcd);
        System.out.println("lcm = "+lcm);
    }
}
