/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.student_grade_manager;

import java.util.Scanner;

/**
 *
 * @author Ahmed abdelhafez
 */
public class Student_Grade_Manager {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter Number of Students: ");
        int size=input.nextInt();
        while(size<=0){
            System.out.println("Please Enter a positive number: ");
            size=input.nextInt();
        }
        Student[] students=new Student[size];
        
        for(int i=0;i<students.length;i++){
            System.out.println("\n---student"+(i+1)+"   ");
            int id;
            boolean isDublicate;
            do{
             isDublicate=false;
                System.out.println("Enter student id:");
                
               id=input.nextInt();
               
               for (int j=0;j<i;j++){
                   if(students[j].getId()==id){
                       System.out.println("ID is already used");
                       isDublicate=true;
                       break;
                   }
               }

            }while(isDublicate);
          input.nextLine();
            System.out.println(" Enter Student name: ");
            
            String name=input.nextLine();
            
            
            
            
            System.out.println("Enter math Grade: ");
            double mathGrade=input.nextDouble();
            
            while(mathGrade<0 || mathGrade>100){
                System.out.println("Invalid!  ");
                mathGrade=input.nextDouble();
            }
                
                System.out.println("Enter science Grade: ");
            double scienceGrade=input.nextDouble();
            
            while(scienceGrade<0 || scienceGrade>100){
                System.out.println("Invalid!  ");
                scienceGrade=input.nextDouble();
                
                
                
            }
            
      students[i] = new Student(id, name, mathGrade, scienceGrade);

        }
        
       
        
      int choice=0;
      do{
        showMenu();
          choice=input.nextInt();
          switch(choice){
            case 1:
                displayAll(students);
                break;
            case 2:
                searchByID(students,input);
                break;
            case 3:
                updateGrades(students,input);
                break;
                
            case 4:
                highestAverage(students);
                break;
           
            case 5:
                displayPassedStudent(students);
                break;
                
            case 6:
                passfailTotals(students);
                break;
            case 0:
                System.out.println("Exit");
                
                break;
            default:
                System.out.println("Invalid! Try againe");
        }
      }while(choice!=0);

    }         

                
           public static void showMenu() {
        System.out.println("\n===== Student Grade Manager =====");
        System.out.println("1. Display all");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }      
           public static void displayAll(Student[] students) {
        System.out.println("\nTotal Students: " + Student.getStudentCount());
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }      
      public static void searchByID(Student[]students,Scanner input){
          
          System.out.println("Enter id to search");

int searchid=input.nextInt();

for(int i=0;i<students.length;i++){
    if(students[i].getId()==searchid){
        students[i].displayInfo();
    return;
}
      }           
             // System.out.println("Student not found.");
public static void updateGrades( Student[]students,Scanner input ){
    
    System.out.println("Enter id to updae");
    int searchID=input.nextInt();
    
 for(int i=0;i<students.length;i++){
  if(students[i].getId()==searchID){
      System.out.println("Enter mathgrade");
             double newMath = input.nextDouble();
                while (newMath < 0 || newMath > 100) {
                    System.out.print("Invalid! Enter new Math grade : ");
                    newMath = input.nextDouble();
                }

                System.out.print("Enter new Science grade : ");
                double newScience = input.nextDouble();
                while (newScience < 0 || newScience > 100) {
                    System.out.print("Invalid! Enter new Science grade (0-100): ");
                    newScience = input.nextDouble();
                }

                students[i].setMathGrade(newMath);
                students[i].setScienceGrade(newScience);

System.out.println("Grades updated!");
                return;
            }
        }
        System.out.println("Student not found.");
    }



  public static void highestAverage(Student[] students) {
        Student topStudent = students[0]; 
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > topStudent.getAverage()) {
                topStudent = students[i];
            }
        }
        System.out.println("\nStudent with Highest Average:");
        topStudent.displayInfo();
    }
  public static void  displayPassedStudent(Student[] students){
      boolean foundpass=false;
      System.out.println("passedStudents");
      for(int i=0;i<students.length;i++){
          if(students[i].getAverage()>=60){
              students[i].displayInfo();
              foundpass=true;
          }
      }
if(!foundpass){
    System.out.println("No student pass");
}
  }
  public static void passfailTotals(Student[]students){
      int countpass=0;
      int countfail=0;
      
      for(int i=0;i<students.length;i++){
          if(students[i].getStatus().equals("Pass")){
              countpass++;
          }else{
              countfail++;
          }
      }
      System.out.println("Passed students: " + countpass);
        System.out.println("Failed students: " + countfail);
    }
}
  

 
    
    

                
       




    


        

