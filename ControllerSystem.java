package studentManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class ControllerSystem 
{

	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		
		ArrayList<Student> students = new ArrayList<>();
		ArrayList<Teacher> teachers = new ArrayList<>();
		
		StudentCourse scourse = new StudentCourse();
		
		
		while(true)
		{
			System.out.println("-------- Student Management System--------");
			System.out.println("1. Add Student");
			System.out.println("2. Add Teacher");
			System.out.println("3. Show Students");
			System.out.println("4. Show Teachers");
			System.out.println("5. Exit");
			
			System.out.println("Enter choice:");
			int choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice)
			{
			case 1:
				System.out.println("Enter Name:");
				String sname = sc.nextLine();
				
				System.out.println("Enter Age:");
				int sage = sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter Gender:");
				String sgender = sc.nextLine();
				
				System.out.println("Enter Student ID:");
				String sid = sc.nextLine();
				
				System.out.println("Enter Course:");
				String scourseName = sc.nextLine();
				
				System.out.println("Enter Marks:");
				int smarks = sc.nextInt();
				
				Student st = new Student(sname, sage, sgender, sid, scourseName, smarks);
				students.add(st);
				System.out.println("Grade: " + scourse.calculateGrade(smarks));
				System.out.println("Student Added Sucessfully...");
				
				break;
				
			case 2:
				System.out.println("Enter Name: ");
				String tname = sc.nextLine();
				
				System.out.println("Enter Age:");
				int tage = sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter Gender:");
				String tgender = sc.nextLine();
				
				System.out.println("Enter Teacher ID:");
				String tid = sc.nextLine();
				
				System.out.println("Enter Subject:");
				String subject = sc.nextLine();
				
				Teacher tch = new Teacher(tname, tage, tgender, tid, subject);
				teachers.add(tch);
				System.out.println("Teacher added sucessfully....");
				break;
				
			    case 3:
			    	  for(Student s : students)
			    	  {
			    		  s.showDetails();
			    		  System.out.println("Grade: " + scourse.calculateGrade(s.getMarks()));
			    		  System.out.println("---------------------");
			    	  }
			    	  
			    	  break;
			    	  
			    case 4:
			    	 for(Teacher t : teachers)
			    	 {
			    		 t.showDetails();
			    		 System.out.println("---------------------");
			    	 }
			    	 
			    	 break;
			    	 
			    case 5:
			    	System.out.println("Exiting....");
			    	sc.close();
			    	return;
			    	
			    	default:
			    		System.out.println("Invalid choice....");
			    		
			    		
			    		
			    
			}	
			
				
		}
		
	}   

}
