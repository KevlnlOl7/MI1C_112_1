package HWK1;




public class MI1C_HWK1_412630153_04 {

    public static void main(String[] args) {
        int dateCode = 20051217;
        int y = dateCode / 10000;
        int m = (dateCode / 100) % 100;
        int d = dateCode % 100;
        System.out.println(" date = " + y +","+ m +","+ d);
        System.out.printf(" date = %04d/%02d/%02d\n", y, m, d);
    }
}
 