/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK7;

/**
 * EX1: 電影票計價，規則如下全票:260軍警票:220半票:190早場:打九折(軍警票不再折扣)午、晚場:不折扣
 */
import java.util.Scanner;

public class MI1C_HWK7_412630153_02 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        double p;
        String x = "y";
        while (x.equalsIgnoreCase("y")) {
            System.out.print("Input time (HH(Space)MM) : ");
            int h = cin.nextInt();
            int m = cin.nextInt();
            if (h < 0 || h > 24 || m < 0 || m > 59) { //這邊要用|| 不能用&& 非常重要 常忘記
                System.out.println("Wrong time format");
                break;
            } else {
                System.out.print("Input type of ticket (1) Regular (2) Police & Army (3) Half => ");
                int t = cin.nextInt();
                {
                    switch (t) {
                        case 1: {
                            p = 260;
                            if (h < 12) {
                                p = p * 0.9;
                            }
                            System.out.printf("price = %.0f\n", p);
                            break;
                        }

                        case 2: {
                            p = 220;
                            System.out.printf("price = %.0f\n", p);
                            break;
                        }
                        case 3: {
                            p = 190;
                            if (h < 12) {
                                p = p * 0.9;
                            }
                            System.out.printf("price = %.0f\n", p);
                            break;
                        }
                        default: {
                            System.out.println("Unknown Ticket ! ");
                            break;
                        }

                    }
                }

            }
            System.out.print("Another ticket ? ");
            x = cin.next();
            if (x.equalsIgnoreCase("n")) {
                System.out.println("Bye ! ");
                break;
            } else if (x.equalsIgnoreCase("y")) {
            } else {
                System.out.println("Unknown Command");
                break;
            }
        }

    }
}

/*
新式寫法
 public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        double p;
        p = 0;
        String x;
        while (true) {
            System.out.print("Input time (HH(Space)MM) : ");
            int h = cin.nextInt();
            int m = cin.nextInt();
            if (h < 0 || h > 24 || m < 0 || m > 59) {
                System.out.println("Wrong time format");
                break;
            } else {
                System.out.print("Input type of ticket (1) Regular (2) Police & Army (3) Half => ");
                int t = cin.nextInt();
            switch (t) {
                case 1 -> {
                    p = 260;
                    if (h < 12) {
                        p = p * 0.9;
                    }
                    System.out.printf("price = %.0f\n", p);
                }
                case 2 -> {
                    p = 220;
                    System.out.printf("price = %.0f\n", p);
                }
                case 3 -> {
                    p = 190;
                    if (h < 12) {
                        p = p * 0.9;
                    }
                    System.out.printf("price = %.0f\n", p);
                }
                default -> System.out.println("Unknown Ticket ! ");
            }
            System.out.print("Another ticket ? ");
            x = cin.next();
            if (x.equalsIgnoreCase("n")) {
                System.out.println("Bye ! ");
                break;
            } else if (x.equalsIgnoreCase("y")) {
            } else {
                System.out.println("Unknown Command");
                break;
            }

        }
    }
 */
