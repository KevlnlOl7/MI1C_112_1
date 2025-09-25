/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK9;

/**
EX:ㄏノforeach璸衡tempt皚(癘魁12る–ら放)キА程程
* (1) 级糶for癹伴盢tempt[]恶[15.0,28.0]ぇ丁睹计
* (2) 级糶foreach癹伴参璸tempt[]い放キА程程
* 2. 繦诀贺=111
    キА:21.538
    程:27.647
    程:16.575
 */
import java.util.*;
public class MI1C_HWK9_412630153_02 {
    public static void main(String[] args){
        Random r = new Random(111);
        double avg = 0, sum = 0, max = -1, min = 29;
        double tempt[] = new double[31];
        for (int i = 0 ; i<tempt.length ; i++){
            tempt[i] = 15+r.nextDouble(13);
            sum+=tempt[i];
        }
        avg = sum/tempt.length;
        
        for (double x : tempt){
            if(max<x){
                max = x;
            }if (min>x){
                min = x;
            }
        }
        System.out.printf("%.3f\n%.3f\n%.3f\n",avg,max,min);
    }
}
