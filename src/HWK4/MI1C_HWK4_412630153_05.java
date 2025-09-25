package HWK4;

/*
EX2: 修改範例二，使其計算2+4+6+...+n的和
*/
import java.util.Scanner;
public class MI1C_HWK4_412630153_05 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int n, sum, cnt;
        cnt = 2;
        sum = 0;
        System.out.print(" Input n : ");
        n = cin.nextInt();
        while ( cnt < n ){
            cnt = cnt+2;
            sum = cnt+sum;
            System.out.println(" cnt = \t"+cnt+"\tsum = "+sum);
        }
        System.out.println("--------------------------");
        System.out.println("sum = "+sum);
    }
    
}
