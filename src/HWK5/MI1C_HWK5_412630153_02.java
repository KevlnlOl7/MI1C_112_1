/*
 撰寫迴圈計算根號值，使用者輸入數值x，程式輸出x根號值，當x =0則停止。
x = 6.25
sqrt(6.25)=2.5
x = -4
sqrt(-4)=2i
0#computation = 2 [停止]
 */
package HWK5;

import java.util.Scanner;

public class MI1C_HWK5_412630153_02 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int cnt;
        double x, x1;
        cnt = 0;
        x = 1;
        x1 = 0;
        
        while (x != 0 ){
            System.out.print("Input x : ");
            x = cin.nextDouble();
        if (x > 0) {
            x1 = Math.sqrt(x);
            System.out.println("sqrt( "+x+" ) = " + x1);
            cnt++;
            
        }else  if (x < 0) {
            x1 = Math.sqrt(-x);
            System.out.println("sqrt( "+x+" ) = "+x1+"i");
            cnt++;
            
            }    
        }
        System.out.println("#computation = "+cnt);

    }
}
