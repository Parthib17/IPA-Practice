package com.string;
import java.util.*;

public class SearchChar {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        String c1 = sc.next();
        char c = c1.charAt(0);

        int i=0;
        for(char x : s.toCharArray()){
            if(x == c){
                System.out.println(i);
                break;
            }
            i++;
        }


        for(i=0;i<s.length();i++){
            if(s.charAt(i) == c){
                System.out.println(i);
                break;
            }
        }
    }
}
