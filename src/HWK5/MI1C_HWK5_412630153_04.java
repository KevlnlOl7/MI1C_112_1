/*
 EX3: 讓使用者輸入欲加總的範圍[lb,ub]，再印出其和。(練習用，實務上請用公式解)Input lb, ub:   37sum=3+4+5+6+7=25
 */
package HWK5;

/**
 *
 * @author USER
 */
import java.util.Scanner;

public class MI1C_HWK5_412630153_04 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int lb, ub, sum;
        System.out.print("Input lb, ub : ");
        lb = cin.nextInt();
        ub = cin.nextInt();
        sum = 0;
        System.out.print("sum = ");
        for (int i = lb; i < ub; i++) {
            sum = sum + i;
            System.out.print(i + " + ");
        }
        sum = sum + ub;
        System.out.println(ub + " = " + sum);
    }
}
