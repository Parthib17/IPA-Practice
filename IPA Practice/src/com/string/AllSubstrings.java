package com.string;
import java.util.*;

public class AllSubstrings{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        List<String> str = new ArrayList<>();

        for(int i=0;i<s.length();i++){
            StringBuilder sb = new StringBuilder();
            for(int j=i;j<s.length();j++){
                sb.append(s.charAt(j));
                str.add(sb.toString());
            }
        }

        System.out.println(str);
    }
}

