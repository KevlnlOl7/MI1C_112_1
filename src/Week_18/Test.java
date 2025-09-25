/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week_18;
//++,--的優先次序很高，高於*、/
import java.util.*;
public class Test {
    public static void main(String [] args){
        int[] a = {40,21,25,48,24};
        System.out.println(Arrays.toString(a));
        System.out.println("--- selection sort ---");
        int n = a.length;
        for (int pass = 0 ; pass<a.length-1;pass++){
            int last = a.length-pass-1;
            int maxIndex = 0;
            for (int i = 0 ; i <=last;i++){
                if (a[pass]>maxIndex){
                maxIndex = i;
            }
            }
            int temp = a[last];
            a[last] = a[maxIndex];
            a[maxIndex] = temp;
        }
        System.out.println("a[] = "+Arrays.toString(a));
    
    
    }
    private static void test4(){
        boolean d; 
        d = true ;
        d = false;
        System.out.println("d ="+d);
        d = (3>5);
        System.out.println("d= "+d);
        double a = 8 , b = 4 , c = -1 ; 
        boolean det = (b*b-4*a*c>=0);
        boolean det 2; //= ..........;
        boolean det3, det4,det5; // ......
        if (det){
            if (det2&&det3)
        }else
            System.out.println("Virtual Root");
    }
    private static void test3(){
        int x, y, z ;
        x=4; y=5; z=x+++y; //(x++)+y
        System.out.println(x+","+z);
        x = 4 ; y = 5 ; z = x+++--y; // (x++)+(--y)
        System.out.println(x+","+z);
    }

    private static void test2(){
        int x = 2 , y = 3;
        x += y*5; //x = x+y*5;
        //x *= y+5; //*=的優先次序很低 所以先y+5
        System.out.println("x = "+x);
    }

    private static void test1(){
        
        int x=10,y=2,z=3;
        y = (x>0)?(y+1):(z-1); //x是否大於0?如果不是y=y+1 ; z=z-1
        System.out.println(y);
        }
}
    

