package HWK2;

/*
撰寫一程式讓使用者輸入姓名與身高(尺, 吋)，並依照規定格式印出。
[執行範例]First name, Last Name: SamuelJackson 
Height: 5  7.5(5呎7 1/2吋)
*** Report*** 
Jackson,Samuel 171.45 cm
*/
import java.util.Scanner;
public class MI1C_HWK2_412630153_02 {
    public static void main (String[] args){
        Scanner cin = new Scanner(System.in);
        String fname, lname;
        double feet, inch, cm;
        System.out.println("Input your name : ");
        fname = cin.next();
        lname = cin.next();
        System.out.println("Input your height : ");
        feet = cin.nextDouble();
        inch = cin.nextDouble();
        cm = feet*30.48+inch*2.54;
        System.out.println("First name, Lname : "+fname+lname+"\nHeight : "+feet+"  "+inch);
        System.out.print("***Report***\n"+lname+","+fname+"  ");
        System.out.printf("%.2f cm\n",cm);
    }
}