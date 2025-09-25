/*
 [合法三角形判別]: 請使用者輸入三角形三邊長，為其辦別是否為合法三角形。
若為不合法三角形，需印出原因。(10%)
 */

import java.util.Scanner;
public class MI1C_24_04 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        double a, b, c;
        System.out.println("Input a, b, c");
        a = cin.nextDouble();
        b = cin.nextDouble();
        c = cin.nextDouble();
        boolean x,y,z;
        x = a+b>c;
        y = a+c>b;
        z = b+c>a;
            if (x && y && z){
                System.out.println("Legal triangle ! ");
            }else{
                System.out.println("Illegal triangle ! ");
                if(a+b<=c){
                    System.out.println(a+" + "+b+" <= "+c);
                }else if (a+c<=b){
                    System.out.println(a+" + "+c+" <= "+b);
                }else if (b+c<=a){
                    System.out.println(b+" + "+c+" <= "+a);
            }
                
            }
    }
    
}
