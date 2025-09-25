/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

import java.util.Scanner;
public class test1_2 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int lb, ub ;
        double j,j1,j2,j3;
        System.out.print("Input lb, ub : ");
        lb = cin.nextInt();
        ub = cin.nextInt();
        System.out.print("pairs = ");
        for (int i = lb;i<=ub;i+=2){
            System.out.print("("+i+","+(i+1)+")");
        }
        System.out.println("\nX\tx^1/4\tx^2/4\tx^3/4");
        for (j = lb;j<=ub;j++){
            j1 = Math.pow(j, 1.0/4);
            j2 = Math.pow(j,2.0/4);
            j3 = Math.pow(j,3.0/4);
            System.out.printf("%.0f\t%.3f\t%.3f\t%.3f\n",j,j1,j2,j3);
        }
    }
}
