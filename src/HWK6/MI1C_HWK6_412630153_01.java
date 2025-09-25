/*
  讓使用者輸入n位同學分數，印出其平均分數、及格者平均，n由使用者輸入。
 */
package HWK6;

import java.util.Scanner;
public class MI1C_HWK6_412630153_01 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int n,pass;
        double s, avg, passavg, t,passt;
        t = 0;
        pass = 0;
        passt = 0;
        System.out.println("Input n : ");
        n = cin.nextInt();
        System.out.println("Input score : ");
        for(int i =1;i<=n;i++){
            s = cin.nextDouble();
            t += s;
            if(s>=60){
               pass++;
               passt+=s;
            }
            
        }
        avg = t/n;
        passavg = passt/pass;
        System.out.println("avg = "+avg+"\npass avg = "+passavg);
    }
}
