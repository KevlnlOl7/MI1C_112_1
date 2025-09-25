package HWK4;

/*
 EX3: 撰寫一程式讓使用者輸入5位同學的分數，計算其總分與平均。
 */

import java.util.Scanner;
public class MI1C_HWK4_412630153_06 {
    public static void main (String[] args){
        Scanner cin = new Scanner(System.in);
        int cnt;
        cnt = 0; //學生初始數量
        double s, t, a; //s = score, t = total, a = avg
        t = 0;
        while ( cnt < 5 ){
            System.out.print("Input no."+(cnt+1)+" : ");
            s = cin.nextDouble();
            t = t+s;
            cnt = cnt+1;
        } 
        a = t/cnt;
        System.out.println("Total = "+t+",\tavg = "+a);
    }
    
}
