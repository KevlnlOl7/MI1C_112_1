/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;
public class MI1C_1019 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int lb,ub,sum;
        sum = 0;
        System.out.println("Input [lb, ub] : ");
        lb = cin.nextInt();
        ub = cin.nextInt();
        for (int i = lb ;i <=ub ; i++ ){
            System.out.println("i = "+i);
            sum = sum+i;
        }
            System.out.println("sum = "+sum);
            
    }
    /*
    public static void test9(String[] args) {
        for (int i = 1;i<=20;i++ ){
            System.out.print("*");
        }
            System.out.println("\n");
    }
    */
    
    /*
    public static void test8(String[] args) {
        for (int i=10 ; i>0;i--){
            System.out.println(i+"-Hello");
        }
    }
    */
    
    /*
    public static void test7 (String[] args){
        Scanner cin = new Scanner(System.in);
        String choice;
        double r ;
        System.out.print("Choice : ");
        choice = cin.next();
        while (choice.equalsIgnoreCase("Yes")){ // ignorecase 為忽略大小寫
            System.out.print("r = ");
            r = cin.nextDouble();
            System.out.println("area = "+Math.PI*r*r);
            System.out.print("Compute again?(Yes/No) : ");
            choice = cin.next();
            }
        System.out.println("Have a nice day ! ");
        }
    }
    */
    
    /*
    public static void test6(String[] args) {
        Scanner cin = new Scanner(System.in);
        String choice;
        double r ;
        System.out.print("Choice : ");
        choice = cin.next();
        while (choice.equals("Yes")){
            System.out.print("r = ");
            r = cin.nextDouble();
            System.out.println("area = "+Math.PI*r*r);
            System.out.print("Compute again?(Yes/No) : ");
            choice = cin.next();
            }
        System.out.println("Have a nice day ! ");
        }
    }
    */
    
    /*
    public static void test5(String[] args) {
        Scanner cin = new Scanner(System.in);
        double r, area;
        r = 1;
        while (r>0){
            if(r>0){
                System.out.print("Input r = ");
                r = cin.nextDouble();
                area = r*r*Math.PI;
                System.out.println("area = "+area);
            }
            System.out.println("r<0, bye !");
        
        }
    }
    */
    
    /*
    public static void test4(String[] args){
        Scanner cin = new Scanner(System.in);
        int n;
        System.out.println("n = ");
        n = cin.nextInt();
        while (n !=0){
           if (n>0){
                System.out.println("Positive");
            }else if (n<0){
                System.out.println("Negative");
            }else{
                System.out.println("zero, bye");
            }  
           System.out.println("n = ");
            n = cin.nextInt();
        }
        
    }
    */
/*        
private static void test3(String[]args){
        Scanner cin = new Scanner(System.in);
        int n, cnt;
        n = 1;
        while ( n != 0 ){
            System.out.println("n = ");
            n = cin.nextInt();
            
        }
    }
}
  */      
    /*
    public static void test2(String[] args){
        Scanner cin = new Scanner(System.in);
        int s,cnt;
        double total, avg;
        cnt = 1;
        total = 0;
        avg = 0;
        System.out.print("Input score : ");
        while (cnt<=5){
            s = cin.nextInt();
            total = total+s;
            cnt++;
        }
         avg = total/cnt;
         System.out.println("total = "+total+"\navg = "+avg);
        
    }
    */
    
    /*
    public static void test1(String[] args) {
        Scanner cin = new Scanner(System.in);
        int cnt, n, sum;
        System.out.println("Input n : ");
        n = cin.nextInt();
        cnt = 2;
        sum = 0;
        while (cnt <= n){
            sum = sum+cnt;
            System.out.println("cnt = "+cnt+", sum = "+sum);
            cnt = cnt+2;
        }
        System.out.println("sum = "+sum);
    }
*/
}

