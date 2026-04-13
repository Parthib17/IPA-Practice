package com.pyq35.Q1;

import java.util.*;

public class Solution {
    public static int find(TravelAgencies[] arr){
        int max = 0;

        for(TravelAgencies t : arr){
            if(t.getPrice() > max){
                max = t.getPrice();
            }
        }
        return max;
    }

    public static TravelAgencies agencyDetails(TravelAgencies[] arr, int regNo, String type){
        for(TravelAgencies t : arr){
            if(t.getFlight() && t.getType().equalsIgnoreCase(type) && t.getRegNo()==regNo){
                return t;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TravelAgencies[] arr = new TravelAgencies[4];

        for(int i=0;i<4;i++){
            int a = sc.nextInt(); sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            int d = sc.nextInt();  sc.nextLine();
            boolean e = sc.nextBoolean();

            arr[i] = new TravelAgencies(a,b,c,d,e);
        }

        int regNo = sc.nextInt(); sc.nextLine();
        String type = sc.nextLine();

        System.out.println(find(arr));
        TravelAgencies res = agencyDetails(arr,regNo,type);
        if(res!=null){
            System.out.println(res.getAgency()+":"+res.getPrice());
        }
    }
}

class TravelAgencies{
    private int regNo;
    private String agency;
    private String type;
    public int price;
    public boolean flight;

    public TravelAgencies(int a,String b,String c,int d,boolean e){
        regNo = a;
        agency = b;
        type = c;
        price = d;
        flight = e;
    }

    public int getPrice(){
        return price;
    }

    public int getRegNo(){
        return regNo;
    }

    public String getType(){
        return type;
    }

    public boolean getFlight(){
        return flight;
    }

    public String getAgency(){
        return agency;
    }
}