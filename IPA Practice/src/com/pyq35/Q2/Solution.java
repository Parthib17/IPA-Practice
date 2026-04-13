package com.pyq35.Q2;

import java.util.Scanner;

public class Solution {
    public static int findPriceForGivenBrand(Phone[] arr, String brand){
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i].getBrand().equalsIgnoreCase(brand)){
                sum += arr[i].getPrice();
            }
        }
        return sum;
    }

    public static Phone getPhoneIdBasedOnOs(Phone[] arr, String os){
        for(int i=0;i<arr.length;i++){
            if(arr[i].getOs().equalsIgnoreCase(os) && arr[i].getPrice() >= 50000){
                return arr[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Phone[] arr = new Phone[4];

        for(int i=0;i<4;i++){
            int a = sc.nextInt(); sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            int d = sc.nextInt(); sc.nextLine();

            arr[i] = new Phone(a,b,c,d);
        }

        String brand = sc.nextLine();
        String os = sc.nextLine();

        int sum = findPriceForGivenBrand(arr, brand);
        if(sum>0){
            System.out.println(sum);
        } else{
            System.out.println("The given Brand is not available");
        }


        Phone res =  getPhoneIdBasedOnOs(arr, os);

        if(res == null){
            System.out.println("No phones are available with specified os and price range");
        } else {
            System.out.println(res.getPhoneId());
        }


    }
}

class Phone{
    private int phoneId;
    private String os;
    private String brand;
    private int price;

    public Phone(int phoneId, String os, String brand, int price){
        this.phoneId = phoneId;
        this.os = os;
        this.brand = brand;
        this.price = price;
    }

    public int getPhoneId(){
        return phoneId;
    }

    public void setPhoneId(int phoneId){
        this.phoneId = phoneId;
    }

    public String getOs(){
        return os;
    }

    public void setOs(String os){
        this.os = os;
    }

    public String getBrand(){
        return brand;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public int getPrice(){
        return price;
    }

    public void setPrice(int price){
        this.price = price;
    }
}
