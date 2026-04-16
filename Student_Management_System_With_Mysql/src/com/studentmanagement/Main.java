package com.studentmanagement;
import com.studentmanagement.config.DatabaseInitializer;
import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;
import java.util.Scanner;

	public class Main {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        StudentService service = new StudentService();

	        DatabaseInitializer.init();

	        while (true) {
	            System.out.println("\n1.Add 2.View 3.Exit");
	            int ch = sc.nextInt();

	            switch (ch) {

	                case 1:
	                    Student s = new Student();
	                    System.out.print("Enter Name: ");
	                    s.setFirstName(sc.next());
	                    service.addStudent(s);
	                    break;

	                case 2:
	                    service.showStudents();
	                    break;

	                case 3:
	                    System.exit(0);
	            }
	        }
	    }
	}

