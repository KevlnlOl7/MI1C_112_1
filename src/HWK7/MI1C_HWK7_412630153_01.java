/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK7;

/**
 * EX2: 假設分數(score)與等第(grade)對應表如下，撰寫一程式接受分數輸入後， 印出其等第0~19(E), 20~39(D),
 * 40~59(C), 60~79(B), 80~99(A), 100(A+)
 */
import java.util.Scanner;

public class MI1C_HWK7_412630153_01 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        while (true) {
            System.out.print("Input score : ");
            int s = cin.nextInt();
            if (s <= 100 && s>=0) {
                s = s / 20;
                switch (s) {
                    case 0: {
                        System.out.println("E");
                        break;
                    }
                    case 1: {
                        System.out.println("D");
                        break;
                    }
                    case 2: {
                        System.out.println("C");
                        break;
                    }
                    case 3: {
                        System.out.println("B");
                        break;
                    }
                    case 4: {
                        System.out.println("A");
                        break;
                    }
                    case 5: {
                        System.out.println("A+");
                        break;
                    }
                }

            } else {
                System.out.println("Unknown Grade !");
                break;
            }

        }
    }
}
/*
JDK 12以後的新語法，雖看起來比較符合人看的，但我依然會重於最原始的，因為不是每家公司都裝有新的JDK，所以舊的較穩。
public static void main(String[] args) { 
        Scanner cin = new Scanner(System.in);
        while (true) {
            System.out.print("Input score : ");
            int s = cin.nextInt();
            if (s <= 100 && s >= 0) {
                s = s / 20;
                switch (s) {
                    case 0 ->System.out.println("E");
                    case 1 ->System.out.println("D");
                    case 2 ->System.out.println("C");
                    case 3 ->System.out.println("B");
                    case 4 ->System.out.println("A");
                    case 5 ->System.out.println("A+");
                }
            }else{
                System.out.println("Unknown grade ! ");
                break;
            }
        }

    }
*/