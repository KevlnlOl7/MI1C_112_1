/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_03 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        System.out.print("Input x and upper bound of y : ");
        double x = cin.nextDouble(), y = cin.nextDouble();
        double pow = 1;
        System.out.println("X\tY\tX**Y");
        System.out.println("----------------------");
       for (int i = 1 ; i <= y ; i++){
           pow *= x;
           System.out.println(x+"\t"+i+"\t"+pow);
       }
    }
}
