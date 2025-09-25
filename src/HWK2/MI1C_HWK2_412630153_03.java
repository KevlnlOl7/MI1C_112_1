package HWK2;

/*
讓使用者輸入時間數字位代碼(hh/mm//ss, 24小時進制)，分解後，依照格式印出。
-本題不可轉換為字串，只能以整數運算來達成
*/
import java.util.Scanner;
public class MI1C_HWK2_412630153_03 {
    public static void main (String[] args){
        Scanner cin = new Scanner(System.in);
        int h,m,s,code;
        System.out.println("Input code : ");
        code = cin.nextInt();
        h = code/10000;
        m = code/100%100;
        s = code%100;
        if ( code >=000000 && code <= 235959){
            System.out.printf("time = %02d:%02d:%02d\n",h,m,s);
        }else{
            System.out.println("Wrong Input ! ");
        }
        
        
        
    }
}