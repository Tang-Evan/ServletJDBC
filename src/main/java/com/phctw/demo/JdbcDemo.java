package com.phctw.demo;

import java.sql.Date;
import java.util.List;
import com.phctw.bean.Student;
import com.phctw.service.StudentServiceImpl;

import com.phctw.dao.StudentDao;

public class JdbcDemo {

	public static void main(String[] args) {
		System.out.println("開始嘗試連接數據庫！");
		StudentServiceImpl s = new StudentServiceImpl(new StudentDao());
		
		//查詢
		List<Student> sls = s.selectStudent();
		for(Student sl : sls) {
			System.out.println(sl);
		}
		System.out.println("---------------------------------------------------");
		
		//新增
		Date sbday5 = Date.valueOf("2000-08-14");
		Student student = new Student("A05", "湯中帥", sbday5, 1, "aven814@gmail.com", "123456");
		Boolean is = s.insertStudent(student);
		System.out.println(is);
		
		List<Student> sls1 = s.selectStudent();
		for(Student sl1 : sls1) {
			System.out.println(sl1);
		}
		System.out.println("---------------------------------------------------");
		
		//更新
		Date Updatesbday = Date.valueOf("1999-05-02");
		Student update_student = new Student("A05","湯大帥", Updatesbday, 1,"aven814@gmail.com","456789");
		int updaterow = s.updateStudent(update_student);
		System.out.println(updaterow);
		
		List<Student> sls2 = s.selectStudent();
		for(Student sl2 : sls2) {
			System.out.println(sl2);
		}
		System.out.println("---------------------------------------------------");
		
		//刪除
		String sno = "A05";
		Boolean deleterow = s.deleteStudent(sno);
		System.out.println(deleterow);
		
		List<Student> sls3 = s.selectStudent();
		for(Student sl3 : sls3) {
			System.out.println(sl3);
		}
		System.out.println("---------------------------------------------------");
		
		//隨機生成學生數據
//		for(int j = 1; j <= 5; j++) {
//			Boolean i = s.insertStudent();
//			System.out.println(i);
//		}
//			
//		List<Student> sls4 = s.selectStudent();
//		for(Student sl4 : sls4) {
//			System.out.println(sl4);
//		}
//		for(int j = 1; j <= 5; j++) {
//		Boolean iss = s.insertStudent();
//		System.out.println(iss);
	}
	}

}

////連接數據庫
//		Connection conn = null; //創建一個數據庫連接
//		PreparedStatement pre = null; //預編語句對象，一般都是用這個而不用Statement
//		ResultSet result = null; //創建一個結果集對象
//
//		try {
//			Class.forName("oracle.jdbc.driver.OracleDriver"); //加載oracle驅動程序
//			System.out.println("開始嘗試連接數據庫!");
//			String url = "jdbc:oracle:thin:@localhost:1521:XE";
//			String user = "system"; //用户名
//			String password = "oracle"; //密码
//			conn = DriverManager.getConnection(url, user, password); //獲取連接
//			System.out.println("連接成功！");
//			String sql = "select * from student"; //預編譯語句
//			pre = conn.prepareStatement(sql); //實現化預編譯語句
//			//pre.setString(1, "02"); //設置參數，前面的1表示參數的索引，而不是表中列名的索引
//			result = pre.executeQuery(); //執行查詢，注意括號中不需要再加參數
//			while (result.next()) {
//				//當結果集不為空時
//				System.out.println(result.getString("sno")+":"+result.getString("sname"));
//			}
//		} catch (Exception e) {
//			// TODO
//			e.printStackTrace();
//		} finally {
//			try {
//				//逐一將上面的幾個對象關閉，因爲不關閉的話會影響性能，且占用資源
//				//注意關閉順序，最後使用的是最後關閉
//				if (result != null) {
//					result.close();
//				}
//				if (pre != null) {
//					pre.close();
//				}
//				if (conn != null) {
//					conn.close();
//				}
//				System.out.println("數據庫連接已關閉");
//			} catch (SQLException e) {
//
//			}
//		}