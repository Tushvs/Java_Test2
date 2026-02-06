package com.lpucode;

//question 4

public class Student1 {
        String name;
        int marksObtained;

        static String collegeName="Lpu";
        static final int  Max_Marks=100;

        Student1(String name,int marksObtained){
            this.name=name;
            this.marksObtained=marksObtained;
        }

        public void printPercentage(){
            double percentage=(marksObtained/ (double) Max_Marks) * 100;
            System.out.printf("Percentage : %.2f%%\n" ,percentage);
        }

        public void printDetails(){
            System.out.println("Name: " + name);
            System.out.println("College: " + collegeName);
            System.out.println("Marks Obtained: " + marksObtained);
            printPercentage();
            System.out.println();
        }


        public static void main(String...args){
            Student1 s1=new Student1("tushar",76);
            Student1 s2=new Student1("yuvraj",66);

            s1.printDetails();
            s2.printDetails();



        }


}
