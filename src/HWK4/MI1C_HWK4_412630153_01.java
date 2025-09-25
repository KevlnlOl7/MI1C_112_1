package HWK4;

/*
 依照使用輸入的分數(score)印出評語，規則如下: (12%)
[80-100]: excellent, [60-79]: good, [50-59]: marginal, [0-49]: try again
 */

import java.util.Scanner;
public class MI1C_HWK4_412630153_01 {
    public static void main (String[] args){
        Scanner cin = new Scanner(System.in);
        double s;
        System.out.print(" Enter your score : ");
        s = cin.nextDouble();
        System.out.println(" Score = "+s);
        if (s >= 0 && s < 50){
            System.out.println(" try again ");
        }else if (s >= 50 && s < 60){
            System.out.println(" marginal ");
        }else if (s >= 60 && s < 80){
            System.out.println(" good ");
        }else if (s >= 80 && s <= 100){
            System.out.println(" excellent ");
        }else{
            System.out.println(" Wrong input ! ");
        }
        
    }
    
}
