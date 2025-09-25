/*
年份格式計算程式，讓使用者輸入六碼換算成yyyy/mm/dd
 */
import java.util.Scanner;

public class NewClass1 {

        public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        String cmd;
        int cnt,lb,ub,n,a, sum,x,y;
        sum = 0;
        System.out.print("Choose (1) sum (2) n! (3) x^y (4)quit: ");
        cmd = cin.next();
        if (cmd.equalsIgnoreCase("1")){
            System.out.print("Input two numbers:");
            lb = cin.nextInt();
            ub = cin.nextInt();
            for (int i =lb;i<=ub;i++){
                sum +=i;
            }
            System.out.println("sum["+lb+","+ub+"] ="+sum+("( = "));
            cmd = cin.next();
        }
        if (cmd.equalsIgnoreCase("2")){
            System.out.print("n = ");
            n = cin.nextInt();
            sum = 1;
            for (int i = 1;i<=n;i++){
                sum = sum*i;
            }
            System.out.println(n+"!= "+sum);
            cmd = cin.next();
        }
        if (cmd.equalsIgnoreCase("3")){
            System.out.print("Input x, y :");
            x = cin.nextInt();
            y = cin.nextInt();
            sum = 1;
            cnt = 1;
            while (cnt<=y){
                sum = sum*x;
                cnt++;
            }
            System.out.println(x+"^"+y+"="+sum);
            cmd = cin.next();
        }
        if (cmd.equalsIgnoreCase("4")){
            System.out.print("bye!");
        }
        cmd = cin.next();
    }
}
