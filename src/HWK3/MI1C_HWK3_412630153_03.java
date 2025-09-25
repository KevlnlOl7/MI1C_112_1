/*
EX1: 已知ax2+bx+c=0的實根判別式D= b2–4ac，請填入空格內容。
*/
package HWK3;

import java.util.Scanner;
public class MI1C_HWK3_412630153_03 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        double a, b, c, d, e, e1, x1, x2;
        System.out.print(" Enter the coefficients of the quadratic equation a, b, and c : ");
        a = cin.nextDouble();
        b = cin.nextDouble();
        c = cin.nextDouble();
        d = Math.pow(b,2)-4*a*c;
        e = -b/(2*a);
        e1 = Math.sqrt(-d)/(2*a);
        if (d<0){
            System.out.printf(" x1 = %.3f+%.3fi\n ", e, e1 );
            System.out.printf(" x2 = %.3f-%.3fi\n ", e, e1 );
            
        }else{
            x1 = (-1*b+Math.sqrt(d))/(2*a);
            x2 = (-1*b-Math.sqrt(d))/(2*a);
            System.out.println(" x1 = "+x1);
            System.out.println(" x2 = "+x2);
        }
        
        
        
    }
}
