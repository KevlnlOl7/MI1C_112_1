/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Finaltest_Practice;

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_06 {
    public static void main(String[] args){
        int h = 5;
        int[][] m = new int[h][h];
        
        for (int i = 0 ; i <m.length;i++){
            System.out.println("");
            for (int j = 0 ; j < m[i].length;j++){
                if (j==i||j+i==h-1){
                    m[i][j]=1;
                    
                }
                System.out.print(m[i][j]+" ");
            }
            
        }
        
    }
}
