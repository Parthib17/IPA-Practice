package com.pyq35.QG10;
import java.util.*;


public class MyClass {

    public static int findCountOfEmployeesUsingCompTransport(Employee[] arr, String branch){
        int c = 0;
        for(Employee e : arr){
            if(e.isCompanyTransport() && e.getBranch().equals(branch)){
                c++;
            }
        }
        return c;
    }

    public static Employee findEmployeeWithSecondHighestRating(Employee[] arr){
        double max = Double.MIN_VALUE;
        double sndMax = Double.MIN_VALUE;

        for(Employee e : arr){
            if(!e.isCompanyTransport()){
                if(e.getRating() > max){
                    sndMax = max;
                    max = e.getRating();
                } else if (e.getRating() < max && e.getRating() > sndMax) {
                    sndMax = e.getRating();
                }
            }
        }

        for(Employee e : arr){
            if(!e.isCompanyTransport() && e.getRating() == sndMax){
                return e;
            }
        }
        return null;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee[] arr = new Employee[4];

        for(int i=0;i<4;i++){
            int a = sc.nextInt(); sc.nextLine();
            String b = sc.nextLine();
            String c = sc.nextLine();
            double d = sc.nextDouble(); sc.nextLine();
            boolean e = sc.nextBoolean(); sc.nextLine();
            
            arr[i] = new Employee(a,b,c,d,e);
        }

        String branch = sc.nextLine();

        int res = findCountOfEmployeesUsingCompTransport(arr, branch);

        if(res>0){
            System.out.println(res);
        } else{
            System.out.println("No such Employees");
        }

        Employee e = findEmployeeWithSecondHighestRating(arr);

        if(e!=null){
            System.out.println(e.getEmployeeId());
            System.out.println(e.getName());
        } else{
            System.out.println("All Employees using company transport");
        }
        
    }
}

class Employee{
    private int employeeId;
    private String name;
    private String branch;
    private double rating;
    private boolean companyTransport;

    public Employee(int employeeId, String name, String branch, double rating, boolean companyTransport){
        this.employeeId = employeeId;
        this.name = name;
        this.branch = branch;
        this.rating = rating;
        this.companyTransport = companyTransport;
    }

    public int getEmployeeId(){
        return employeeId;
    }

    public String getName(){
        return name;
    }

    public String getBranch(){
        return branch;
    }

    public double getRating(){
        return rating;
    }

    public boolean isCompanyTransport(){
        return companyTransport;
    }
}
