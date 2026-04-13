package com.pyq35.QG1;
import java.util.*;

public class Solution{
    public static int findAvg(Course[] arr, String admin){
        int avg=0;
        int s=0,n=0;
        for(Course c : arr){
            if(c.admin.equalsIgnoreCase(admin)){
                s+=c.quiz;
                n++;
            }
        }

        if(n!=0){
            avg = s/n;
        }
        return avg;
    }

    public static Course[] sortCourse(Course[] arr, int handson){
        List<Course> ls = new ArrayList<>();
        for(Course c : arr){
            if(c.handson<handson){
                ls.add(c);
            }
        }

        if(ls.isEmpty()){
            return null;
        }

        ls.sort(Comparator.comparing(Course::getHandson));

        return ls.toArray(new Course[0]);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Course[] arr = new Course[4];
        for(int i=0;i<4;i++){
            int a = sc.nextInt(); sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            int d = sc.nextInt();
            int e = sc.nextInt();

            arr[i] = new Course(a,b,c,d,e);
        }

        sc.nextLine();
        String admin = sc.nextLine();

        int handson = sc.nextInt();

        int r1 = findAvg(arr,admin);
        if(r1>0){
            System.out.println(r1);
        } else{
            System.out.println("No Course found");
        }



        Course[] r2 = sortCourse(arr,handson);

        if(r2!=null){
            for(Course c : r2){
                System.out.println(c.name);
            }
        } else{
            System.out.println("No Course found with mentioned attribute.");
        }

    }
}

class Course{
    public int id;
    public String name;
    public String admin;
    public int quiz;
    public int handson;

    public Course(int a,String b,String c,int d,int e){
        id=a;
        name=b;
        admin=c;
        quiz=d;
        handson=e;
    }

    public int getHandson(){
        return handson;
    }
}