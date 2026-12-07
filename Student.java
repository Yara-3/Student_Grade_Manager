/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.student_grade_manager;

/**
 *
 * @author Ahmed abdelhafez
 */
class Student {
     private final int id;
    private String name;  
  private double mathGrade;
  private double scienceGrade;
  private double average;
  private static int studentCount=0;
  private String status;
  
  
 public Student(int id, String name){
     this(id,name,0.0,0.0);
     
 }

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }
 

    public static void setStudentCount(int studentCount) {
        Student.studentCount = studentCount;
    }

     public static int getStudentCount() {
       
        return studentCount;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
       if(getAverage()>=60.0){
           return "Pass";
       } else{
           return "Fail";
       }
    }

    public void setStatus(String status) {
        this.status = status;
    }

   

   

   


    public double getAverage() {
        return (mathGrade+scienceGrade)/2.0;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public void setMathGrade(double mathGrade) {
        if(mathGrade>=0 && mathGrade<=100){
            System.out.println("Accepted Grade");
                    this.mathGrade = mathGrade;

        }else{
            System.out.println("Rejected invalid value");
        }
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        
      if(scienceGrade>=0 && scienceGrade<=100){
            System.out.println("Accepted Grade");
                    this.scienceGrade = scienceGrade;

            
        }else{
            System.out.println("Rejected invalid value");
        }  
        
        
    }

   

    public void setName(String name) {
        this.name = name;
    }

  

    public   void displayInfo(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("mathGrade: "+mathGrade);
        System.out.println("scienceGrade: "+scienceGrade);
        System.out.println("Avarage: "+average);
        System.out.println("status:  "+status);
    }
    
    
}
