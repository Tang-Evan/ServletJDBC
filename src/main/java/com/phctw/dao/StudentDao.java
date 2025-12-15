package com.phctw.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.phctw.bean.Student;

public class StudentDao {
	
	String jdbcUrl = "jdbc:oracle:thin:@localhost:1521:XE";
	String jdbcUsername = "system";
	String jdbcPassword = "oracle";
	
	public List<Student> selectStudent(){   
		//查詢學生資料
		List<Student> students = new ArrayList<>();
				
				try {
					Class.forName("oracle.jdbc.driver.OracleDriver"); //加載oracle驅動程序
					//連接數據庫
					Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword);
					
					//執行查詢
					String sql = "SELECT * FROM student ORDER BY sno";
					PreparedStatement pre = conn.prepareStatement(sql);
					ResultSet rs = pre.executeQuery();
					
					//處理結果集
					while(rs.next()) {
						String sno = rs.getString("sno");
						String sname = rs.getString("sname");
						Date sbday = rs.getDate("sbday");
						int ssex = rs.getInt("ssex");
						String smail = rs.getString("smail");
						String spwd = rs.getString("spwd");
						
						//創建學生對象並添加到列表
						Student student = new Student(sno, sname, sbday, ssex, smail, spwd);
						students.add(student);
					}
					
					//關閉連接
					rs.close();
					pre.close();
					conn.close();
				}catch(SQLException e){
					e.printStackTrace();
				} catch (ClassNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				return students;
	}
	
	public Integer insertStudent(Map<String,Student> students){
		//新增學生資料
		Integer success = 0;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver"); // 加載 Oracle 驅動程式
			try (Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)){ //連接數據庫
				//System.out.println("開始嘗試連接數據庫!");
				
				//執行插入
				String sql = " INSERT INTO student (sno, sname, sbday, ssex, smail, spwd) VALUES (?, ?, ?, ?, ?, ?)";
				PreparedStatement pre = conn.prepareStatement(sql);
				
				for(Map.Entry<String, Student> student : students.entrySet()) {
					pre.setString( 1, student.getValue().getSno());
					pre.setString( 2, student.getValue().getSname());
					pre.setDate( 3, student.getValue().getSbday());
					pre.setInt( 4, student.getValue().getSsex());
					pre.setString( 5, student.getValue().getSmail());
					pre.setString( 6, student.getValue().getSpwd());
					
					success += pre.executeUpdate();
				}
			}catch(SQLException e){
				e.printStackTrace();
			}
		} catch(Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return success;
	}

	public Integer updateStudent(Student student) {
		//更新學生資料
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver"); // 加載 Oracle 驅動程式
			try (Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)){ //連接數據庫
				//System.out.println("開始嘗試連接數據庫!");
				
				//執行插入
				String sql = " UPDATE student SET sname = ?, sbday = ?, ssex = ?, smail = ?, spwd = ? WHERE sno = ?";
				PreparedStatement pre = conn.prepareStatement(sql);
				
				pre.setString( 1, student.getSname());
				pre.setDate( 2, student.getSbday());
				pre.setInt( 3, student.getSsex());
				pre.setString( 4, student.getSmail());
				pre.setString( 5, student.getSpwd());
				pre.setString( 6, student.getSno());
				
				int updatedRows = pre.executeUpdate();
				if(updatedRows > 0) {
					System.out.println("更新學生資料成功！");
					return updatedRows;
				}else {
					System.out.println("更新學生資料失敗！");
				}
			}catch(SQLException e){
				e.printStackTrace();
			}
		} catch(Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return -1;
	}
	
	public Boolean deleteStudent(String sno){
		//刪除學生資料
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver"); // 加載 Oracle 驅動程式
			try (Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUsername, jdbcPassword)){ //連接數據庫
				//System.out.println("開始嘗試連接數據庫!");
				
				//執行插入
				String sql = " DELETE FROM student WHERE sno = ?";
				PreparedStatement pre = conn.prepareStatement(sql);
				
				pre.setString( 1, sno);
				
				int updatedRows = pre.executeUpdate();
				if(updatedRows > 0) {
					System.out.println("刪除學生資料成功！");
					return true;
				}else {
					System.out.println("刪除學生資料失敗！");
				}
			}catch(SQLException e){
				e.printStackTrace();
			}
		} catch(Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	//其它方法
}
