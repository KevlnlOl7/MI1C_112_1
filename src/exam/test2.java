/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;


import java.util.Scanner;
public class test2 {
public static void main(String[] args){
    Scanner cin = new Scanner(System.in);
    int i,j,k,h;
    System.out.print("Input h : ");
    h = cin.nextInt();
    for (i=1;i<=h;i++){
        System.out.println("");
        for(j=1;j<=h-i;j++){
            System.out.print(" ");}
        for(k=1;k<=2*i-1;k++){
            System.out.print("*");
            }
        }
        System.out.println("");
}
    }

    

