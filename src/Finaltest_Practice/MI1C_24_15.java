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
public class MI1C_24_15 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int num = cin.nextInt();
        
        for (int i = 2 ; i <= num ; i++ ){
            boolean prime = true;
            for (int j = 2 ; j <= Math.sqrt(i);j++){
                if (i%j==0){
                    prime = false;
                    break;
                }
            }
            if (prime){
                System.out.print(i+" ");
            }
            
        }
        System.out.println("are prime");
    }
}
