/*
 EX6:已知本利和公式T = A* (1+r)p, 讓使用者輸入本金、年利率與期數，印出每年平均利息收入。
 */
package HWK5;

/**
 *
 * @author USER
 */
import java.util.Scanner;

public class MI1C_HWK5_412630153_03 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String a;
        int m, p; //money,period
        double i, y; //interest, year interest
        System.out.println("Choice : ");
        a = cin.next();
        while (a.equalsIgnoreCase("Yes")) {
            System.out.print("Input A, r, p : ");
            m = cin.nextInt();
            i = cin.nextDouble();
            p = cin.nextInt();
            y = ((m * Math.pow(1 + i, p)) - m)/p;
            System.out.println("Annual-interestincome = NT$ " + y);
            System.out.println("Continue ? ( Yes/No )");
            a = cin.next();
        }
        System.out.println("Have a nice day ! ");
    }
}
