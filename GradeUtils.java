package com.profound;

public class GradeUtils
{
	public static String CalculateGrade(double gpa)
	{
		   if (gpa >= 9)
	            return "A";
	        else if (gpa >= 7)
	            return "B";
	        else if (gpa >= 5)
	            return "C";
	        else
	            return "D";
	}
}
