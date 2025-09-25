/*
假設稅率計算方式如下: 
年收入24萬以下的人免稅，24萬(含)以上則課徵6%的稅，100萬以上課徵13%。
撰寫一程式讓使用者輸入年收入後(income)，印出其應付稅額
*/

package HWK3;

import java.util.Scanner;
public class MI1C_HWK3_412630153_01 {
    public static void main (String[] args){
        Scanner cin = new Scanner(System.in);
        double income, tax ;
        System.out.print(" Enter your income : ");
        income = cin.nextDouble();
        if (income<240000){
            tax = 0;
        }else if (income>=240000 && income<1000000){
            tax = income*0.06;
        }else{
            tax = income*0.13;
        }
        System.out.println(" tax = "+tax);
    }
    
}
