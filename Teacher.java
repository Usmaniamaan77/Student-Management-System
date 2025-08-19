package studentManagementSystem;

public class Teacher extends Person
{
	private String teacherId;
	private String subject;
	
	public Teacher(String name, int age, String gender, String teacherId, String subject) 
	{
		super(name, age, gender);
		this.teacherId = teacherId;
		this.subject = subject;
	}

	public String getTeacherId() {
		return teacherId;
	}

	public String getSubject() {
		return subject;
	}
	
	
	
	public void setTeacherId(String teacherId) {
		this.teacherId = teacherId;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	@Override
	
	public void showDetails()
	{
		System.out.println("Teacher ID :" + teacherId + "Subject :" + subject);
	}
	
}
