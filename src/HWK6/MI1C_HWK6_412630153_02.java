/*
讓使用者輸入一正整數，並判別其是否為質數。[提示]: 質數指的是除了1與其本身之外，沒有任何因數的整數。
 */
package HWK6;

import java.util.Scanner;
public class MI1C_HWK6_412630153_02 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int b;
        boolean prime;
        prime = true;
        
        System.out.println("Input i : ");
        b = cin.nextInt();
        if (b<=1){
            System.out.println("Wrong Input ! ");
            prime = false;
        }else{
           for (int i = 2;i<=Math.sqrt(b);i++){
            if (b%i==0){
                prime = false;
                }
            }
        }
        if (!prime){
            System.out.println("Not a prime");
        }else{
            System.out.println("Is a prime");
        }
    }
}