package studentManagementSystem;

public class StudentCourse extends Course
{
	@Override
	
	public String calculateGrade(int marks)
	{
		if(marks >= 85) 
			return "A";
		
		else if(marks >= 70)
			return "B";
		
		else if(marks >= 50)
			return "C";
		else 
			return "Fail";
	}

}
