package com.pyq35.QDemo;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Chair[] arr = new Chair[n];
        for(int i=0;i<n;i++){
            
        }
    }
}


class Brand{
    public int id;
    public String name;
    public double rating;

    public Brand(int id,String name, double rating){
        this.id=id;
        this.name=name;
        this.rating=rating;
    }
}

class Chair{
    public int id;
    public String type;
    public double price;
    public Brand brand;

    public Chair(int id, String type, double price, Brand brand){
        this.id = id;
        this.type = type;
        this.price = price;
        this.brand=brand;
    }
}