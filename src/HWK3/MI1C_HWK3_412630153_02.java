/*
EX3: 依照輸入學號後印出其等級與畢業學年
講義取的變數有誤 int rank 輸出卻變grade
*/
package HWK3;

import java.util.Scanner;
public class MI1C_HWK3_412630153_02 {
    public static void main (String [] args){
        Scanner cin = new Scanner(System.in);
        int id, degree, year, dep, rank;
        System.out.print(" Enter your student ID : "); 
        id = cin.nextInt(); //學號共有9碼
        degree = id/10000%10; //第五碼 也可以id%100000/10000 
        year = id/1000000; //前三碼
        dep = id/1000%1000;//第四到六碼 %就是要取幾個餘數打幾個零 兩個就100,三個就1000 也可以id%1000000/1000
        rank = id%1000;  //末三碼 取三個所以%1000
        if (degree == 0){
            System.out.println(" Degree : "+degree+" (College) ");
            System.out.println(" Year : "+year);
            System.out.println(" Dept : "+dep);
            System.out.println(" Rank : "+rank);
        }else if (degree == 2){
            System.out.println(" Degree : "+degree+" (Graduate) ");
            System.out.println(" Year : "+year);
            System.out.println(" Dept : "+dep);
            System.out.println(" Rank : "+rank);
        }else{
            System.out.println(" Wrong ID ! ");
        }
        
    }
    
    
    
}
