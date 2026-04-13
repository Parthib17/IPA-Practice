package com.pyq35.Q3;
import java.util.*;

public class Solution{
    public static int findLoc(Institute[] arr,String loc){
        int s = 0;
        for(Institute i : arr){
            if(i.getLoc().equalsIgnoreCase(loc)){
                s+=i.getNoOfCleared();
            }
        }

        return s;
    }

    public static Institute update(Institute[] arr, String name){
        for(Institute i : arr){
            if(i.getName().equalsIgnoreCase(name)){
                int temp = (i.getNoOfPlaced() * 100) / i.getNoOfCleared();
                String g = temp >= 80 ? "A" : "B";
                i.setGrade(g);
                return i;
            }
        }

        return null;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Institute[] arr = new Institute[4];
        for(int i=0;i<4;i++){
            int a = sc.nextInt(); sc.nextLine();
            String b = sc.nextLine();
            int c = sc.nextInt();
            int d = sc.nextInt();  sc.nextLine();
            String e =  sc.nextLine();

            arr[i] = new Institute(a,b,c,d,e);
        }

        String loc = sc.nextLine();
        String name = sc.nextLine();
        if(findLoc(arr,loc) != 0)
            System.out.println(findLoc(arr,loc));
        else
            System.out.println("There are no cleared students in this particular location");

        Institute res = update(arr,name);

        if(res != null){
            System.out.println(res.getName() + "::" + res.getGrade());
        } else{
            System.out.println("No Institute is available with the specified name");
        }
    }
}

class Institute{
    private int id;
    private String name;
    private int noOfPlaced;
    private int noOfCleared;
    private String loc;
    private String grade;

    public Institute(int a, String b, int c, int d, String e){
        id = a;
        name = b;
        noOfPlaced = c;
        noOfCleared = d;
        loc = e;
    }

    public String getName(){
        return name;
    }

    public String getLoc(){
        return loc;
    }

    public int getNoOfPlaced(){
        return noOfPlaced;
    }

    public int getNoOfCleared(){
        return noOfCleared;
    }

    public void setGrade(String grade){
        this.grade = grade;
    }

    public String getGrade(){
        return grade;
    }
}