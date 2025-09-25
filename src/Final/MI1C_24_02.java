/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
import java.util.*;
public class MI1C_24_02 {
    public static void main(String[] args){
        Scanner cin = new Scanner(System.in);
        System.out.print("No of students : ");
        int stuNo = cin.nextInt();
        int[] score = new int [stuNo];
        int pass = 0, total = 0, fail = 0,passn = 0, failn = 0;
        double passa = 0 , totala = 0 , faila = 0 ;
        System.out.print("Score : ");
        for (int i = 0 ; i < stuNo ; i++){
            score[i] = cin.nextInt();
            total += score[i];
            if (score[i]<60){
                failn += score[i];
                fail++;
            }else{
                passn += score[i];
                pass++;
            }
        }
        totala = stuNo/total;
        faila = failn/fail;
        passa = passn/pass;
        System.out.println("avg = "+totala+" avg(>=60) = "+passa+" avg(<60) = "+faila);
    }   
}