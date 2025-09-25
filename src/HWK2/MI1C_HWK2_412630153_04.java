package HWK2;

/*
求解方程式ax2+bx+c=0，已知𝑥=−𝑏±√𝑏2−4𝑎𝑐2𝑎
[提示]: 如何執行根號運算，使用Math.sqrt(x)函數double a= 5, b; 
b= Math.sqrt(4*a) ; b=√4𝑎
[執行範例]: 為避免有虛根，假設輸入的值b2-4ac總是大於等於0
[solve] aX**2 + bX +c = 0 
input a, b, c = -4  8  3
x1 = -0.32287565553229536,x2=2.3228756555322954
 */
import java.util.Scanner;
public class MI1C_HWK2_412630153_04 {
    public static void main (String[] args){
        Scanner cin = new Scanner(System.in);
        double a, b, c, d, x1, x2;
        System.out.println(" [solve] aX**2 + bX +c = 0 ");
        System.out.print(" Enter the coefficients of the quadratic equation a, b, and c : ");
        a = cin.nextDouble();
        b = cin.nextDouble();
        c = cin.nextDouble();
        d = b*b-4*a*c;
        x1 = (-1*b+Math.sqrt(d))/(2*a);
        x2 = (-1*b-Math.sqrt(d))/(2*a);
        if (d >= 0) {
            System.out.println(" x1 = " + x1);
            System.out.println(" x2 = " + x2);
        } else {
            System.out.println(" No Real Roots ! ");
        }
    }
}
