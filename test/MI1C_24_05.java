/*
 依照使用輸入的分數(score)印出評語，規則如下: (12%)
[80-100]: excellent, [60-79]: good, [50-59]: marginal, [0-49]: try again
 */

import java.util.Scanner;
public class MI1C_24_05{
    public static void main(String[]args){
        Scanner cin = new Scanner(System.in);
        double s;
        System.out.print("Input your score : ");
        s = cin.nextDouble();
        if ( s >= 80 && s <=100 ){
            System.out.println("excellent");
        }else if (s >= 60){
            System.out.println("good");
        }else if (s >= 50){
            System.out.println("marginal");
        }else if (s >= 0){
            System.out.println("try again");
        }else{
            System.out.println("Wrong Input ! ");
        }
    }
}