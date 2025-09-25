/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

import java.util.Scanner;
public class test2_2 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int a,b,gcd,lcm;
        gcd=lcm=1;
        System.out.print("Input a, b : ");
        a = cin.nextInt();
        b = cin.nextInt();
        for (int i =1;i<=a&&i<=b;i++){
            if (a%i==0&&b%i==0){
                gcd=i;
            }   
        }
        lcm=(a*b)/gcd;
        System.out.println("gcd = "+gcd+"\tlcm = "+lcm);
    }
}
