package com.studentmanagement.dao;
import com.studentmanagement.config.DataBaseConfig;
import com.studentmanagement.model.Student;
import java.sql.*;
import java.util.*;

	public class StudentDao{

	    // CREATE
	    public boolean addStudent(Student s) {
	        String sql = "INSERT INTO students(student_id, first_name, last_name, date_of_birth, email, phone, department) VALUES (?, ?, ?, ?, ?, ?, ?)";

	        try (Connection conn = DataBaseConfig.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, s.getStudentId());
	            ps.setString(2, s.getFirstName());
	            ps.setString(3, s.getLastName());
	            ps.setDate(4, new java.sql.Date(s.getDob().getTime()));
	            ps.setString(5, s.getEmail());
	            ps.setString(6, s.getPhone());
	            ps.setString(7, s.getDepartment());

	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	        return false;
	    }

	    // READ
	    public List<Student> getAllStudents() {
	        List<Student> list = new ArrayList<>();
	        String sql = "SELECT * FROM students";

	        try (Connection conn = DataBaseConfig.getConnection();
	             Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {

	            while (rs.next()) {
	                Student s = new Student();
	                s.setId(rs.getInt("id"));
	                s.setStudentId(rs.getString("student_id"));
	                s.setFirstName(rs.getString("first_name"));
	                s.setLastName(rs.getString("last_name"));
	                list.add(s);
	            }

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	        return list;
	    }

	    // UPDATE
	    public boolean updateStudent(Student s) {
	        String sql = "UPDATE students SET first_name=?, last_name=? WHERE id=?";

	        try (Connection conn = DataBaseConfig.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, s.getFirstName());
	            ps.setString(2, s.getLastName());
	            ps.setInt(3, s.getId());

	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	        return false;
	    }

	    // DELETE
	    public boolean deleteStudent(int id) {
	        String sql = "DELETE FROM students WHERE id=?";

	        try (Connection conn = DataBaseConfig.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            return ps.executeUpdate() > 0;

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	        return false;
	    }
	}

