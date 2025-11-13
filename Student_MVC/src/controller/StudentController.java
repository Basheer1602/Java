package controller;
import java.util.*;

import model.Student;


public class StudentController {
	public ArrayList<Student> students=new ArrayList<>();
	Scanner sc=new Scanner(System.in);
	
	public void add() {
		System.out.println("Enter Student Name: ");
		String name=sc.nextLine();
		System.out.println("Enter Department: ");
		String dept=sc.nextLine();
		System.out.println("Enter Gender: ");
		String gender=sc.nextLine();
		System.out.println("Enter id: ");
		int id=sc.nextInt();
		sc.nextLine();
		
		Student s=new Student(name,dept,gender,id);
		students.add(s);
	}
	
	public void read() {
		if(students.isEmpty()) {
			System.out.println("No Students");
		}
		else {
			System.out.println("\n--Students List--");
			for(Student s:students) {
				s.display();
				System.out.println("\n");
			}
		}
	}
	
	public void update() {
		System.out.println("Enter id: ");
		int id=sc.nextInt();
		sc.nextLine();
		boolean found=false;
		
		for(Student s:students) {
			if(s.id==id) {
				System.out.println("Enter new Name: ");
				s.Stu_Name=sc.nextLine();
				System.out.println("Enter new Dept: ");
				s.Department=sc.nextLine();
				System.out.println("Enter new Gender: ");
				s.Gender=sc.nextLine();
				System.out.println("Enter new id: ");
				s.id=sc.nextInt();
				found=true;
				System.out.println("Updated....");
				break;
			}
		}
	}
	
	public void delete() {
		System.out.println("Enter id to delete");
		int id=sc.nextInt();
		sc.nextLine();
		
        Iterator<Student> itr = students.iterator();
        boolean deleted = false;
        while (itr.hasNext()) {
            Student b = itr.next();
            if (b.id == id) {
                itr.remove();
                deleted = true;
                System.out.println("Book deleted successfully!");
                break;
            }
        }
        if (!deleted) {
            System.out.println("Book ID not found.");
        
	}
	
}
	
}
