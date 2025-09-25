/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_01 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        System.out.print("Input the range : ");
        int num1 = cin.nextInt();
        int num2 = cin.nextInt();
        int odd = 0, even = 1;
        for (int i = num1 ; i <= num2 ; i++){
            if (i%2!=0){
                odd+=i;
            }else{
                even*=i;
            }
        }
        System.out.println("Sum of odds = "+odd);
        System.out.println("Product of evens = "+even);
    }
}
