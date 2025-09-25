/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK7;

/**
 * EX2: 利用手機前四碼判別所屬電信業者(現在已非如此) 中華電信門號：0910, 0911, 0912, 0919, 0921, 0928, 0932,
 * 0933, 0934, 0937, 0963, 0972 台灣大哥大門號：0918, 0920, 0922, 0935, 0939, 0952,
 * 0953, 0958, 0970 遠傳電信門號：0916, 0917, 0926, 0930, 0931,0936, 0955
 */
import java.util.Scanner;

public class MI1C_HWK7_412630153_03 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        while (true){
            System.out.print("Tel : ");
            int tel = cin.nextInt();
            if (tel>=900000000&&tel<=999999999){
            tel = tel/1000000%100;
                System.out.print("Telecom : ");
            switch (tel){
                case 10,11,12,19,21,28,32,33,34,37,63,72:{
                    System.out.println("CHT");
                    break;
                }case 18,20,22,35,39,52,53,58,70:{
                    System.out.println("TWM");
                    break;
                }case 16,17,26,30,31,36,55:{
                    System.out.println("FET");
                    break;
                }default:{
                    System.out.println("Unknown Telecom ! ");
                    break;
                }
            }
        }else{
                System.out.println("Wrong input ! ");
                break;
            }
        
            
        }
    }
    
}
/*新式寫法
public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        while (true) {
            System.out.print("Tel : ");
            int tel = cin.nextInt();
            if (tel >= 900000000 && tel <= 999999999) {
                tel = tel / 1000000 % 100;
                System.out.print("Telecom : ");
                switch (tel) {
                    case 10, 11, 12, 19, 21, 28, 32, 33, 34, 37, 63, 72 ->System.out.println("CHT");
                    case 18, 20, 22, 35, 39, 52, 53, 58, 70 ->System.out.println("TWM");
                    case 16, 17, 26, 30, 31, 36, 55 ->System.out.println("FET");
                    default ->System.out.println("Unknown Telecom ! ");
                }
            } else {
                System.out.println("Wrong input ! ");
                break;
            }

        }
    }
*/