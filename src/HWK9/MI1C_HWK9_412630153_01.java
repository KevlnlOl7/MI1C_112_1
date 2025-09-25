/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK9;

/**
 EX1: 將各月份天數，以初始化設值的方式儲存在一整數陣列monthday中，讓使用者輸入一個日期，而後印出該日期是今年的第幾天，考慮閏年。
 1.
輸入日期:2016 10 25
2016/10/25是今年第299天
 */
import java.util.*;

public class MI1C_HWK9_412630153_01 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int y, m, d;
        int[] monthDays = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        while (true) {
            System.out.print("Input Year Month Day ( yyyy mm dd ) : ");
            y = cin.nextInt();
            m = cin.nextInt();
            d = cin.nextInt();
            int days = d;
            if (y >= 0 && m > 0 && m < 13 && d > 0 && d < 32) {
                for (int i = 1; i < m; i++) {
                    if (y % 4 == 0 && y % 100 != 0 || y % 400 == 0) {
                        monthDays[2] = 29;
                        days += monthDays[i];
                    } else {
                        monthDays[2] = 28;
                        days += monthDays[i];
                    }
                }
                System.out.printf("%d/%d/%d 是今年的第%d天\n",y,m,d,days);
            } else {
                break;
            }
        }
        System.out.println("Wrong Input (y<0 || m<1 || m>12 || d<1 || d>31) ");
    }
}
