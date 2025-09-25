package HWK2;

/*
撰寫一程式讓使用者輸入梯形的上底、下底與高，並印出其面積。
[執行範例]: 
lengths of the parallel sides= 5.5 7.5
height = 5
area of the trapezoid = 32.5
*/
import java.util.Scanner;
public class MI1C_HWK2_412630153_01{
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        double up, down, height, area;
        System.out.println("Input upper, lower, and height : ");
        up = cin.nextDouble();
        down = cin.nextDouble();
        height = cin.nextDouble();
        area = (up+down)*height/2;
        System.out.println("area = "+area);
    }
}