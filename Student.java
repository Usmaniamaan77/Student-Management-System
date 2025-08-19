package studentManagementSystem;

public class Student extends Person
{
	private String studentId;
	private String course;
	private int marks;
	
	public Student(String name, int age, String gender, String studentId, String course, int marks)
	{
		super(name, age, gender);
		this.studentId = studentId;
		this.course = course;
		this.marks = marks;
	}

	public String getStudentId() {
		return studentId;
	}

	public String getCourse() {
		return course;
	}

	public int getMarks() {
		return marks;
	}
	
	
	
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	@Override
	
	public void showDetails()
	{
	
		System.out.println(" Student Id:" + studentId +  " Course: " + course +  " Marks:" + marks);
	}
	
	
	

}
