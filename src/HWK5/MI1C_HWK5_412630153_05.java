/*
 EX4: 承EX3，但只計算範圍內等差級數的和，以下輸入為計算[10,37]中7的倍數的和。
 */
package HWK5;


import java.util.Scanner;

public class MI1C_HWK5_412630153_05 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int lb, ub, m, sum;
        System.out.print("Input lb, ub, m : ");
        lb = cin.nextInt();
        ub = cin.nextInt();
        m = cin.nextInt();
        sum = 0;
        System.out.print("sum = ");
        for (int i = lb; i <= ub; i++) {
            if (i % m == 0) {
                sum = sum + i;
                System.out.print(i);
                if (i != ub && i + 7 <= ub) {
                    System.out.print(" + ");
                }
            }
        }
        System.out.println(" = " + sum);
    }
}
