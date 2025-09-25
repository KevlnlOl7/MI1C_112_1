/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HWK9;

/**
 * EX: 撰寫一程式，在陣列中搜尋特定值，最後印出查詢結果 4. Input a score: 82 [47] 82 [88] 82 #no=2
 */
import java.util.*;

public class MI1C_HWK9_412630153_04 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        int studNo = 100;
        int cnt = 0;
        int[] score = new int[studNo];
        Random r = new Random(111);
        for (int i = 0; i < score.length; i++) {
            score[i] = r.nextInt(101);
        }
        int key = 0;
        while (true) {
            if (key >= 0 && key <= 100) {
                cnt=0;
                System.out.print("Input a score : ");
                key = cin.nextInt();
                for (int i = 0; i < score.length; i++) {
                    if (score[i] == key) {
                        cnt++;
                        System.out.println("[" + i + "]" + key);
                    }
                }
                System.out.println("#no = " + cnt);
            }
        }

    }
}
