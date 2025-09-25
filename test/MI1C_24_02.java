/*
 2.[打折計算]: 某吃到飽餐廳提供A餐(399)，B餐(550)等二種餐點，並依照人數進行打折，
規則如下(假設同桌客人均會點同樣的餐點)，撰寫一程式計算消費總金額。
(a)人數4以下: 不打折
(b)人數4~8(不含): 全部打8折
(c)人數8(含)以上: 前8人個打8折，超過8人個的部分打65折。
 */
import java.util.Scanner;
public class MI1C_24_02{
   public static void main (String[]args){
       Scanner cin = new Scanner(System.in);
       String m;
       int p, p1, s1, s2;
       double t;
       p1 = 8;
       s1 = 399;
       s2 = 550;
       t = 0;
       System.out.println("Input (Meal, No) : ");
       m = cin.next();
       p = cin.nextInt();
       if (m.equals("A")){
           if(p<4){
               t = p*s1;
           }else if (p<8){
               t = p*s1*0.8;
           }else if (p>=8){
               t = (p1*s1*0.8)+((p-p1)*s1*0.65);
           }
           System.out.printf("total = %.0f \n",t);
       }else if (m.equals("B")){
           if(p<4){
               t = p*s2;
           }else if (p<8){
               t = p*s2*0.8;
           }else if (p>=8){
               t = p1*s2*0.8+((p-p1)*s2*0.65);
           }
           System.out.printf("total = %.0f \n",t);
       }else{
           System.out.println("Wrong Input ! ");
       }
   }
}
        
