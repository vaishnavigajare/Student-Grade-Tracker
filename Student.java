package com.profound;

public class Student
{
	private String name;
	private int c;
	private int cpp;
	private int html;
	private int java;
	private double gpa;
	private String grade;
	
	public Student(String name, int c, int cpp, int html, int java) 
	{
		this.name = name;
		this.c = c;
		this.cpp = cpp;
		this.html = html;
		this.java = java;
		calculateGPAAndGrade();
	}
	 private void calculateGPAAndGrade()
	 {
	        int total =c+cpp+html+java;
	        gpa = (total / 4.0) / 10;
	        grade = GradeUtils.CalculateGrade(gpa);
	  }
	 public String getName()
	 {
		 return name;
	 }
	 public int getC() 
	 {
		 return c;
	 }
	 public int getCpp()
	 {
		 return cpp;
	 }
	 public int getHtml() 
	 {
		 return html;
	 }
	 public int getJava() 
	 {
		 return java;
	 }
	 public double getGpa() 
	 {
		 return gpa;
	 }
	 public String getGrade()
	 {
		 return grade;
	 }
}
