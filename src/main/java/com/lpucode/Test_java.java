package com.lpucode;

import java.util.Scanner;

//question 2
public class Test_java {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the n: ");
        int n=sc.nextInt();
        sc.nextLine();
        System.out.print("enter the str: ");
        String str=sc.nextLine();
        String st=str.toUpperCase();
        String rs="";
        for(int i=1; i<=n; i++){
            rs= rs + st;
        }
        System.out.println(rs);
        System.out.println(rs.length());

    }

}
