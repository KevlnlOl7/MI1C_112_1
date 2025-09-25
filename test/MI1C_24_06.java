/*
 圓形相關計算(周長、面積、體積)，依照使用者輸入的指令來執行運算•背景資料:
已知以下公式 Circumference:2rArea:r2Volume: 4/3r
 */

import java.util.Scanner;
public class MI1C_24_06{
    public static void main(String[]args){
        Scanner cin = new Scanner(System.in);
        String cmd;
        double a, b, c, r;
        System.out.print("CMD> ");
        cmd = cin.next();
        r = cin.nextDouble();
        System.out.println("r = "+r);
        a = 2*Math.PI*r;
        b = Math.PI*r*r;
        c = 4.0/3.0*Math.PI*r*r*r;
        if (cmd.equals("cir")){
            System.out.printf("circumference = %.3f\n", a);
        }else if (cmd.equals("area")){
            System.out.printf("area = %.3f\n",b);
        }else if (cmd.equals("vol")){
            System.out.printf("volume = %.2f\n ", c);
        }
        
    }
}