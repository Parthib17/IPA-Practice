package com.pyq35.QG11;
import java.util.*;

public class Solution {

    public static int findPointsForGivenSkill(Player[] arr, String skill){
        int s = 0;

        for (Player p : arr){
            if(p.getSkill().equalsIgnoreCase(skill)){
                s+=p.getPoint();
            }
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player[] arr = new Player[4];

        for(int i=0;i<4;i++){
            int a = sc.nextInt(); sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            int d = sc.nextInt(); sc.nextLine();

            arr[i] = new Player(a,b,c,d);
        }


    }

}

class Player{
    private int id;
    private String skill;
    private String lvl;
    private int point;

    public Player(int id, String skill, String lvl, int point){
        this.id = id;
        this.skill = skill;
        this.lvl = lvl;
        this.point = point;
    }

    public int getId(){
        return id;
    }

    public String getSkill(){
        return skill;
    }

    public String getLvl(){
        return lvl;
    }

    public int getPoint(){
        return point;
    }
}
