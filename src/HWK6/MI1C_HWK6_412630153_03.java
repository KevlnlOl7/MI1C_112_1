/*
 輸入出生年分(西元紀年)，並判斷是否為閏年。(a)若輸入的西元紀年小於1900，則持續要求使用者需輸入正確年份為止。(b)承(a)，若使用者連續輸入錯誤三次，則結束程式執行(但只要輸入一次對了，就可打消之前記錄)。
 */
package HWK6;

import java.util.Scanner;

public class MI1C_HWK6_412630153_03 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int y, cnt;
        cnt = 1;
        System.out.println("Input year : ");
        y = cin.nextInt();
        do {
            if (y >= 1900) {
                y = cin.nextInt();
                if (y % 4 == 0 && (y % 100 != 0 || y % 400 == 0)) {
                    System.out.println("Leap year");
                } else {
                    System.out.println("Not a leap year");
                }
                cnt = 0;
            } else {
                System.out.println("Try again" + "\nWrong time(s) : " + cnt);
                cnt++;
            }
        } while (cnt <= 3);
        if (cnt > 3) {
            System.out.println("Over 3 times bye !");
        }

    }
}
