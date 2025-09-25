package HWK5;

/*
 但讓使用者輸入欲印出的符號種類與個數(symbol,no)=   #5
 */


import java.util.Scanner;
public class MI1C_HWK5_412630153_11 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        String symbol;
        int no;
        System.out.println("Input (symbol,no) : ");
        symbol = cin.next();
        no = cin.nextInt();
        for (int i=1; i<=no; i++){
            System.out.print(symbol);
        }
            System.out.println("\n");
    }
}
