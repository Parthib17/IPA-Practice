package com.string;

import java.util.Scanner;

public class InsertChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String c1 = sc.next();
        char c = c1.charAt(0);
        int pos = sc.nextInt();

        String res = "";

        for(int i=0;i<s.length();i++){
            if(i==pos){
                res += String.valueOf(c);
            }
                res += String.valueOf(s.charAt(i));

        }

        System.out.println(res);

        String r="";
        for(int i=0;i<s.length();i++){
            if(i!=pos){
                r += String.valueOf(s.charAt(i));
            }
        }

        System.out.println(r);
    }
}
