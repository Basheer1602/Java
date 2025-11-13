package view;

import java.util.*;

import controller.StudentController;
public class StudentView {
	public void startApp() {
		Scanner sc=new Scanner(System.in);
		StudentController controller=new StudentController();
		
		int c;
		do {
			System.out.println("\n--Menu--");
			System.out.println("1.Add Sudent");
			System.out.println("2.View Studetns");
			System.out.println("3.Update Studetn");
			System.out.println("4.Delete");
			System.out.println("5.Exit");
			System.out.println("\nEnter your Choice: ");
			c=sc.nextInt();
			sc.nextLine();
			switch(c) {
			case 1:
				controller.add();
				break;
			case 2:
				controller.read();
				break;
			case 3:
				controller.update();
				break;
			case 4:
				controller.delete();
				break;
			case 5:
				System.out.println("Exiting..");
				break;
			default:
				System.out.println("Invalid");
			}
		}while (c!=5);
		
		sc.close();
	}

}
