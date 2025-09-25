/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_07 {
    public static void main(String[] args){
        int[][] m1 = {
            {18, 22, 37, 35, 21, 0},
            {99, 44, 59, 36, 77, 0},
            {22, 33, 66, 55, 44, 0},
            {0 ,  0,  0,  0, 0, 0}
        };
        int temp;
        System.out.println("=== print m1[][] ===");
        for (int i = 0 ; i < m1.length;i++){
            for (int j = 0 ; j < m1[i].length;j++){
                System.out.print(m1[i][j]+"\t");
                
            }
            System.out.println("");
        }
        System.out.println("=== column swapping ===");
        for (int i = 0 ; i < m1.length;i++){
            for (int j = 0 ; j < m1[i].length;j++){
                temp = m1[i][1];
                m1[i][1] = m1[i][4];
                m1[i][4] = temp;
            }
        }
        System.out.println(m1[1][1]);
        }
    }

