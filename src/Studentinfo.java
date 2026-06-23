package src;

import java.util.Scanner;

public class Studentinfo {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        //collect student information
        System.out.println("Enter Full Name: ");
        String fullName = input.nextLine();

        System.out.println("Enter index number: ");
        String indexNumber = input.nextLine();


        System.out.println("Enter Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.println("Select Gender(Male/Female): ");
        String gender = input.nextLine();

        System.out.println("Enter Department: ");
        String department= input.nextLine();

        System.out.println("Enter Academic Level: ");
        int level =input.nextInt();


        System.out.println("Enter GPA: ");
        double gpa =input.nextDouble();

        //Determine adult status
        String adultStatus;

        if (age>=18){
            adultStatus = "Yes";
        }else{
            adultStatus = "No";
        }

        //Determine academic classification
        String academicClass;

        if (gpa >=4.5 && gpa <=5.0){
            academicClass = "Frist Class";
        }else if (gpa >=4.0){
            academicClass="Second Class Upper";
        }   else if (gpa >=3.5){
            academicClass="Second Class Lower";
        }else {
            academicClass="Pass";
        }

        //Display student profile
        System.out.println("\n==== STUDENT PROFILE ====");
        System.out.println("Name: " + fullName);
        System.out.println("Index Number: " + indexNumber);
        System.out.println("Age: " + age);
        System.out.println("Gender: " +gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("GPA: " + gpa);
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);
        System.out.println("================================");










    }
}
