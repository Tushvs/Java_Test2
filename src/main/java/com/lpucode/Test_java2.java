package com.lpucode;
import java.util.Scanner;

//question 3
public class Test_java2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of array : ");
        int n=sc.nextInt();
       int [] arr=new int[n];
        System.out.println(" enter " + n + " elements: ");
       for(int i=0; i<n; i++){
           arr[i]=sc.nextInt();
       }
        System.out.println("here is our array : ");
       for(int element: arr){
           System.out.print(element + " ");
       }
       int bigger=Integer.MIN_VALUE;
       int secondbigger=Integer.MIN_VALUE;
       for(int i=0; i<arr.length; i++){
           if(arr[i]>bigger){
               secondbigger=bigger;
               bigger=arr[i];
           } else if (arr[i] >secondbigger && arr[i]!=bigger) {
               secondbigger=arr[i];
           }
       }
        System.out.println();
        System.out.println("second largest element is: ");
        System.out.println(secondbigger);
        System.out.println("largest element: ");
        System.out.println(bigger);




    }
}
