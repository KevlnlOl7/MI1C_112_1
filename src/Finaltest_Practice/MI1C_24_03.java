/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
// 使用Scanner持續讓使用者輸入整數
        // 判斷輸入的數字是否為質數
        // 如果輸入0，則結束程序
 */
import java.util.*;
public class MI1C_24_03 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        System.out.print("Input Number : ");
        while(true){
            
          
        int x = cin.nextInt();
        if (x==0){
            break;
        }
        int prime = 1;
        for (int i = 2 ; i<=Math.sqrt(x);i++){
            if (i%x==0){
                prime = 1;
            }else{
                prime = 0;
            }
        }
        if (prime == 1){
            System.out.println(x+" is a prime");
        }else{
            System.out.println(x+" is not a prime");
        }  
        }
        
    }
}
