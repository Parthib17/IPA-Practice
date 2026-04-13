package com.pyq35.Q6;

import java.util.*;


public class Solution{
    public static Integer[] getPrice(Medicine[] arr,String dis){
        List<Integer> ls = new ArrayList<>();

        for(Medicine m : arr){
            if(m.dis.equalsIgnoreCase(dis)){
                ls.add(m.price);
            }
        }
        if(ls.isEmpty()){
            return null;
        }

        Collections.sort(ls);
        return ls.toArray(new Integer[0]);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Medicine[] arr = new Medicine[4];

        for(int i=0;i<4;i++){
            String a = sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            int d = sc.nextInt(); sc.nextLine();

            arr[i] = new Medicine(a,b,c,d);
        }

        String dis = sc.nextLine();

        Integer[] res = getPrice(arr,dis);

        if(res!=null){
            for(int x : res){
                System.out.println(x);
            }
        }

    }
}

class Medicine{
    public String name;
    public String batch;
    public String dis;
    public int price;

    public Medicine(String a,String b,String c,int d){
        name = a;
        batch = b;
        dis = c;
        price = d;
    }
}