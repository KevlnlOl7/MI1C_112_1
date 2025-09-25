package HWK4;

/*
 圓形相關計算(周長、面積、體積)，依照使用者輸入的指令來執行運算•背景資料:
已知以下公式 Circumference:2rArea:r2Volume: 4/3r
 */

import java.util.Scanner;
public class MI1C_HWK4_412630153_04 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        String cmd;
        double r, f;
        System.out.print("CMD> ");
        cmd = cin.next();
        r = cin.nextDouble();
        if (cmd.equals("cir")){
            f = 2*Math.PI*r;
            System.out.printf("r = %.2f \ncircumference = %.3f\n", r, f);
        }else if(cmd.equals("area")){
            f = Math.PI*r*r;
            System.out.printf("r = %.2f \narea = %.2f\n",r,f);
        }else if(cmd.equals("vol")){
            f = 4.0/3*Math.PI*r*r*r;
            System.out.printf("r = %.1f \nvolume = %.3f\n",r,f);
        }
    
}
}
