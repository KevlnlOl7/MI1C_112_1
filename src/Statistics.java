/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.Scanner;
import java.text.DecimalFormat;

public class Statistics {
//20.1 33.5 21.7 58.4 23.2 110.8 30.9 24 74.8 60

    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("#.00");
        Scanner cin = new Scanner(System.in);
        String cmd;
        int n;
        double a1, sd, a, sum, mean, lb, ub, mp;
        sum = 0;
        mean = 0;
        System.out.println("CMD> ");
        cmd = cin.next();
        if (cmd.equalsIgnoreCase("mean")) {
            System.out.println("Input n : ");
            n = cin.nextInt();
            System.out.println("Input "+n+" numbers : ");
            for(int i = 0; i<n; i++){
                a = cin.nextFloat();
                sum += a;
                
            }
            mean = sum/n;
            String mean1 = df.format(mean);
            System.out.println("mean = "+mean1);
            System.out.println("CMD> ");
            cmd = cin.next();
        }
        
        if (cmd.equalsIgnoreCase("Variance")) {
            System.out.println("Input mean : ");
            mean = cin.nextFloat();
            System.out.println("Input n : ");
            n = cin.nextInt();
            System.out.println("Input "+n+" numbers : ");
            for (int i =0; i<n;i++){
                a = cin.nextFloat();
                a1 = a-mean;
                a1 = Math.pow(a1,2);
                sum += a1;
                System.out.println("a1 = "+a1);
            }
            System.out.println("sum = "+sum);
            sum /= (n-1);
            System.out.println("Variance = "+sum);
            sd = Math.sqrt(sum);
            System.out.println("Standard Deviation = "+sd);
            System.out.println("CMD> ");
            cmd = cin.next();
        }
        if (cmd.equalsIgnoreCase("Classv")){
            System.out.println("Input lb, ub : ");
            lb = cin.nextDouble();
            ub = cin.nextDouble();
            mp = ub-lb;
            System.out.println("Input n : ");
            n = cin.nextInt();
            for (int i = 0;i<n;i++){
                
            }
        }
            
    }

}
