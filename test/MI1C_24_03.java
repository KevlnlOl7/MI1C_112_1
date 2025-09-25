/*
  [一元二次方程式] 撰寫一程式求解ax2+bx+c=0，讓使用者輸入常數a, b,c常數再求解。(20%)  
其中x=(−b±√b2−4ac)/2a
有虛根
 */

import java.util.Scanner;
public class MI1C_24_03{
    public static void main(String[]args){
        Scanner cin = new Scanner(System.in);
        double a, b, c, d, e, x1, x2;
        System.out.println("Input a, b, c : ");
        a = cin.nextDouble();
        b = cin.nextDouble();
        c = cin.nextDouble();
        d = b*b-4*a*c;
        e = -b/(2*a);
        if (d>=0){
            x1 = (-b+Math.sqrt(d))/(2*a);
            x2 = (-b-Math.sqrt(d))/(2*a);
            System.out.println("x1 = "+x1+"x2 = "+x2);
        }else {
            x1 = Math.sqrt(-d)/(2*a);
            x2 = Math.sqrt(-d)/(2*a);
            System.out.println("x1 = "+e+" + "+x1+" i "+"x2 = "+e+" + "+x2+" i ");
        }
            
        
    }
}