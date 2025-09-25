/*
 1.[基本列印] 撰寫一程式讓使用者輸入聯立方程式的參數，並印出如下之輸出。(10%)
Input parameters: 5  6  7  3  5  9  (假設都為整數) 
5x+6y=7  (用TAB隔開各項目)
3x+5y=9  (用TAB隔開各項目)
 */

/**
 *
 * @author USER
 */
import java.util.Scanner;
public class MI1C_24_01{
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        int a, b, c, d, e, f;
        System.out.print("Input a, b, c ,d ,e ,f : ");
        a = cin.nextInt();
        b = cin.nextInt();
        c = cin.nextInt();
        d = cin.nextInt();
        e = cin.nextInt();
        f = cin.nextInt();
        System.out.println(a+"x\t"+"+\t"+b+"y\t"+"=\t"+c);
        System.out.println(d+"x\t"+"+\t"+e+"y\t"+"=\t"+f);
    }
}
