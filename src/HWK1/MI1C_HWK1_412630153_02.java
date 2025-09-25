package HWK1;



//EX1: 撰寫一程式，印出以下公式的計算結果
//(1)已知a=1, b=3, c= (a*a*a)+3*(a*a)*b+3*a*(b*b)+(b*b*b) 
//(2)已知x=3.5, y=2.2, z =(2*(x*x)+1)/(3*y+x-1)

public class MI1C_HWK1_412630153_02 {

    public static void main(String[] args) {
        int a, b, c;
        double x, y, z, j;

        a = 1; //第一題
        b = 3;
        c = (a * a * a) + 3 * (a * a) * b + 3 * a * (b * b) + (b * b * b);
        System.out.println("c = " + c);

        x = 3.5;//第二題
        y = 2.2;
        z = (2 * (x * x) + 1) / (3 * y + x - 1);
        System.out.println("z = " + z);
    }
}
