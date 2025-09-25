package HWK2;

/*
讓使用者輸入三角形三邊長，並用海龍公式(如下)算出面積
*/
import java.util.Scanner;
public class MI1C_HWK2_412630153_05 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        double a, b, c, s, area;
        System.out.print(" Enter the length of three edges (a,b,c) : ");
        a = cin.nextDouble();
        b = cin.nextDouble();
        c = cin.nextDouble();
        s = (a+b+c)/2;
        area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
        System.out.println(" Area = "+area);
    }
}
