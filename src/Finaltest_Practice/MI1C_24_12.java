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
public class MI1C_24_12 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        System.out.print("Input upper limit: ");
        int num = cin.nextInt();

        for (int j = 2; j <= num; j++) {
            boolean prime = true;
            for (int i = 2; i <= Math.sqrt(j); i++) {
                if (j % i == 0) {
                    prime = false;
                    break; // 如果找到一個因數，就沒必要繼續檢查了
                }
            }
            if (prime) {
                System.out.println(j + " is a prime");
            }
        }
    }
}
