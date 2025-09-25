package HWK1;



//撰寫一程式TestBall.java
//已知球體半徑r=3.5 cm，計算其體積v。
//[程式輸出]: r=3.5 cm球體體積=179.503 ml
//球體體積公式 = 4/3*pi*(r*r*r)
//講義P19, EX2, 但改為印出
//r=3.5 cm   球體體積=179.503 ml
//r=4.0 cm	球體體積=??? ml
//r=4.5 cm	球體體積=??? ml

public class MI1C_HWK1_412630153_03 {

    public static void main(String[] args) {
        double r, w, p, v;
        r = 3.5; //單位:cm
        w = 4.0 / 3.0; //這邊要注意，即使是整數後面也要補.0因為是資料型態是double，非常重要！！！不然系統不會計入
        p = 3.14;
        v = w * p * (r * r * r);
        System.out.println("While r = " + r + "\t" + "v = " + v + " ml"); //球體體積為v
        r = 4.0; //單位:cm
        v = w * p * (r * r * r);
        System.out.println("While r = " + r + "\t" + "v = " + v + " ml"); //球體體積為v
        r = 4.5; //單位:cm
        v = w * p * (r * r * r);
        System.out.println("While r = " + r + "\t" + "v = " + v + " ml"); //球體體積為v
    }
}
