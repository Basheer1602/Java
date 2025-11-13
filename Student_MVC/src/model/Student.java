package model;

public class Student {
	public String Stu_Name;
	public String Department;
	public String Gender;
	public int id;
	public String getStu_Name() {
		return Stu_Name;
	}
	public void setStu_Name(String stu_Name) {
		Stu_Name = stu_Name;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public String getGender() {
		return Gender;
	}
	public void setGender(String gender) {
		Gender = gender;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Student(String stu_Name, String department, String gender, int id) {
		super();
		Stu_Name = stu_Name;
		Department = department;
		Gender = gender;
		this.id = id;
	}
	
	public void display() {
		System.out.println("Student Name: "+Stu_Name);
		System.out.println("Department: "+Department);
		System.out.println("Gender: "+Gender);
		System.out.println("Id: "+id);

	}
}
