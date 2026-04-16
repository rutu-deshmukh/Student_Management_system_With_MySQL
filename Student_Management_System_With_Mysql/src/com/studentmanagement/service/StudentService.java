package com.studentmanagement.service;
import com.studentmanagement.dao.StudentDao;
import com.studentmanagement.model.Student;

	import java.util.List;

	public class StudentService {

	    private StudentDao dao = new StudentDao();

	    public void addStudent(Student s) {
	        if (dao.addStudent(s)) {
	            System.out.println("Student Added!");
	        } else {
	            System.out.println("Failed!");
	        }
	    }

	    public void showStudents() {
	        List<Student> list = dao.getAllStudents();
	        for (Student s : list) {
	            System.out.println(s.getId() + " " + s.getFirstName());
	        }
	    }
	}

