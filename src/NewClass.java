import java.util.Scanner;
        
/*public class NewClass {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int number1, number2, sum;
        System.out.println("please type the first number : ");
        number1 = input.nextInt();
        System.out.println("please type the second   number : ");
        number2 = input.nextInt();
        sum = number1+number2;
        System.out.println(" number1 = "+number1+" + "+" number2 = "+number2+" + "+" sum = "+sum);
    }
*/
public class NewClass {
    public static void main(String[] args) {
        
        Scanner cin = new Scanner(System.in);
        int cnt = 0;
        double s, avg, sum = 0;
        
        System.out.println("Input score (enter a negative number to finish): ");

        while (true) {
            s = cin.nextDouble();

            if (s < 0) {
                break;
            }

            sum += s;
            cnt++;
        }

        if (cnt > 0) {
            avg = sum / cnt;
            System.out.println("sum = " + sum + ", avg = " + avg);
        } else {
            System.out.println("No valid scores were entered. Cannot calculate average.");
        }
    }
}

    
