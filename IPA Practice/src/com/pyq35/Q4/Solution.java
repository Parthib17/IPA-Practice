package com.pyq35.Q4;
import java.util.*;

public class Solution{
    public static Inventory[] Replenish(Inventory[] arr, int limit){
        List<Inventory> ls = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i].getThreshold() <= limit){
                ls.add(arr[i]);
            }
        }

        if(ls.isEmpty()){
            return null;
        }

        return ls.toArray(new Inventory[0]);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Inventory[] arr = new Inventory[4];

        for(int i=0;i<4;i++){
            String a = sc.nextLine();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = sc.nextInt(); sc.nextLine();

            arr[i] = new Inventory(a,b,c,d);
        }

        int limit = sc.nextInt();

        Inventory[] res = Replenish(arr, limit);

        for(Inventory x : res){
            if(x.getThreshold() > 75){
                System.out.println(x.getInventoryId()+" Critical Filling");
            } else if(x.getThreshold() <= 75 && x.getThreshold() >=50){
                System.out.println(x.getInventoryId()+" Moderate Filling");
            } else{
                System.out.println(x.getInventoryId()+" Non-Critical Filling");
            }
        }
    }
}

class Inventory{
    private String inventoryId;
    private int maximumQuantity;
    private int currentQuantity;
    private int threshold;

    public Inventory(String inventoryId, int maximumQuantity, int currentQuantity, int threshold){
        this.inventoryId = inventoryId;
        this.maximumQuantity = maximumQuantity;
        this.currentQuantity = currentQuantity;
        this.threshold = threshold;
    }

    public String getInventoryId(){
        return inventoryId;
    }

    public int getMaximumQuantity(){
        return maximumQuantity;
    }

    public int getCurrentQuantity(){
        return currentQuantity;
    }

    public int getThreshold(){
        return threshold;
    }

    public void setInventoryId(String inventoryId){
        this.inventoryId = inventoryId;
    }

    public void setMaximumQuantity(int maximumQuantity){
        this.maximumQuantity = maximumQuantity;
    }

    public void setCurrentQuantity(int currentQuantity){
        this.currentQuantity = currentQuantity;
    }

    public void setThreshold(int threshold){
        this.threshold = threshold;
    }

}