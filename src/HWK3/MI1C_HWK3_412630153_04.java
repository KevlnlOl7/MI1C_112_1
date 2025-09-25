/*
合法三角形判別: 請使用者輸入三角形三邊長，為其辦別是否為合法三角形
*/

package HWK3;

import java.util.Scanner;
public class MI1C_HWK3_412630153_04 {
    public static void main (String[] args){
        Scanner cin = new Scanner(System.in); 
        double a, b, c, s, area ;
        System.out.print(" Enter the lengths of the three sides of the triangle a, b, c : ");
        a = cin.nextDouble();
        b = cin.nextDouble();
        c = cin.nextDouble();
        s = (a+b+c)/2;
        area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
        if ( area == 0 ){
            System.out.println(" Illegal triangle ! ");
        }else{
            System.out.print(" Legal triangle ,");
            System.out.printf(" area = %.2f\n", area);
        }
            
    }
    
    
}
