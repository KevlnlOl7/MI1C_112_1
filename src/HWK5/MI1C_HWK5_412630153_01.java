/*
 讓使用者持續輸入學生分數(以負數表示輸入結束)，最後印出平均分數。
 */
package HWK5;

import java.util.Scanner;

public class MI1C_HWK5_412630153_01 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int cnt;
        double s, avg, sum;
        System.out.print("Input score : ");
        cnt = 0;
        s = 0; //欺騙程式用
        avg = 0;
        sum = 0;
        while (s>=0){
            s =cin.nextInt();
            cnt++;
            sum += s;
        }
        avg = sum/cnt;
        System.out.println("sum = "+sum+", avg = "+avg);
    }

}
