package HWK4;

/*
EX3: 某科目舉行三次考試，2次及格(含)以上者，印出”pass”，否則印出”try again”。
int test1, test2, test3; // 記錄三次考試的成績
int cnt = 0; // 記錄及格的次數
test1 = cin.nextInt();  
test2 = cin.nextInt();  
test3 = cin.nextInt();
 */

import java.util.Scanner;

public class MI1C_HWK4_412630153_02 {

   public static void main(String[] args){
       Scanner cin = new Scanner(System.in);
       int test1, test2, test3, cnt;
       cnt = 0;
       System.out.println("Input test 1, 2, 3 : ");
       test1 = cin.nextInt();
       test2 = cin.nextInt();
       test3 = cin.nextInt();
       if (test1 >= 60){
           cnt = cnt+1;    
       }if (test2 >= 60){
           cnt = cnt+1;
       }if (test3 >= 60){
           cnt = cnt+1;
       }
       if(cnt>=2){
           System.out.println("Pass ! ");
       }else{
           System.out.println("Fail ! ");
       }
   }
}