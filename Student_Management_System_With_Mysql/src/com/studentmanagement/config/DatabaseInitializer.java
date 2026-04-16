package com.studentmanagement.config;
import java.sql.Connection;
import java.sql.Statement;

	public class DatabaseInitializer {

	    public static void init() {
	        try (Connection conn = DataBaseConfig.getConnection();
	             Statement stmt = conn.createStatement()) {

	            stmt.execute("CREATE TABLE IF NOT EXISTS students (" +
	                    "id INT AUTO_INCREMENT PRIMARY KEY," +
	                    "student_id VARCHAR(20)," +
	                    "first_name VARCHAR(50)," +
	                    "last_name VARCHAR(50)," +
	                    "date_of_birth DATE," +
	                    "email VARCHAR(100)," +
	                    "phone VARCHAR(15)," +
	                    "department VARCHAR(50))");

	            stmt.execute(
	                    "CREATE PROCEDURE GetStudentsByDepartment(IN dept VARCHAR(50)) " +
	                            "BEGIN SELECT * FROM students WHERE department = dept; END"
	            );

	            System.out.println("Database Ready!");

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }
	}

