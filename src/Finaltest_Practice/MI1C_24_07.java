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
public class MI1C_24_07 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        while(true){
          System.out.print("Input an Integer : ");  
          int num = cin.nextInt();  
          if (num==0){
              break;
          }
          boolean prime = num>=2;
          for (int i = 2 ; i <=Math.sqrt(num);i++ ){
              if (num%i==0){
                  prime = false;
              break;
          }
        }
        if (prime){
              System.out.println(num+" is a prime");
          }else{
              System.out.println(num+" is not a prime");
          }
        
    }
}
}
