package com.pyq35.Q5;
import java.util.*;


public class Solution{
    public static Movie[] getMovie(Movie[] arr,String genre){
        List<Movie> ls = new ArrayList<>();
        for(Movie m : arr){
            if(m.genre.equalsIgnoreCase(genre)){
                ls.add(m);
            }
        }

        if(ls.isEmpty()){
            return null;
        }

        ls.sort(Comparator.comparing(Movie::getName).reversed());

        return ls.toArray(new Movie[0]);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Movie[] arr = new Movie[4];

        for(int i=0;i<4;i++){
            String a = sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            int d = sc.nextInt(); sc.nextLine();

            arr[i] = new Movie(a,b,c,d);
        }

        String genre = sc.nextLine();

        Movie[] res = getMovie(arr,genre);

        if(res!=null){
            for(Movie x : res){
                if(x.bud > 80000000)
                    System.out.println("High Budget Movie");
                else
                    System.out.println("Low Budget Movie");
            }

            for(Movie x : res){
                System.out.println(x.name);
            }
        }

    }
}

class Movie{
    public String name;
    public String comp;
    public String genre;
    public int bud;

    public Movie(String a,String b,String c,int d){
        name = a;
        comp = b;
        genre = c;
        bud = d;
    }

    public String getName(){
        return name;
    }
}