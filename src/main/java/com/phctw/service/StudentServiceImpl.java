package com.phctw.service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import com.phctw.bean.Student;
import com.phctw.dao.StudentDao;

public class StudentServiceImpl implements StudentService{
	private StudentDao studentDao; //注入studentDao依賴
	
	//構造函數或依賴注入來設置StudentDao
	public StudentServiceImpl(StudentDao studentDao) {
		this.studentDao = studentDao;
	}
	
	public List<Student> selectStudent(){
		//在這裏執行查詢操作，然後返回操作結果
		
		return studentDao.selectStudent();
	}
	
	private static int counter = 1;
	
	public static String generateSno() {
		//生成學生編號
		String sno = "A" + String.format("%04d", counter);
		counter++; //自增計數器
		return sno;
	}
	
	//sname
	String[] lastNames = {"王", "李", "張", "劉", "陳", "楊", "黃", "趙", "周", "吳", "湯", "鄧", "鄒"};//13
	String[] middleNames = {"小", "中", "大", "微", "巨", "高", "矮", "胖", "瘦", "細", "粗", "寬"};//12
	String[] endNames = {"明", "華", "強", "紅", "軍", "娟", "雨", "峰", "靜", "翔","奇","平"};//12
	
	@Override
	public Integer insertStudent(int num){
		//在這裏執行插入操作，然後返回操作結果
		Map<String,Student> m = new HashMap<>();
		Random random = new Random();
		for(int j = 1; j <= num; j++) {
			//sno ——>調用generateSno方法
			String sno = generateSno();
			
			//sname
			String sname = lastNames[random.nextInt(lastNames.length)] + middleNames[random.nextInt(middleNames.length)] + endNames[random.nextInt(endNames.length)];
			
			//sbday
			LocalDate start = LocalDate.of(1990, 1, 1);
			LocalDate end = LocalDate.of(2005, 12, 31);
			LocalDate sb = start.plusDays(random.nextLong() % (end.toEpochDay() - start.toEpochDay()));
			Date sbday = java.sql.Date.valueOf(sb);
			
			//ssex
			int ssex = random.nextInt(2);
			Student student = new Student(sno, sname, sbday, ssex, "PHCTWSTUDENT001@GMAIL.COM", "123456");
			m.put(sno, student);
		}
		
		return studentDao.insertStudent(m);
	}
	
	@Override
	public Integer updateStudent(Student student){
		//在這裏執行更新操作，然後返回受影響的行數
		return studentDao.updateStudent(student);
	}
	
	@Override
	public Boolean deleteStudent(String sno){
		//在這裏執行刪除操作，然後返回操作結果
		return studentDao.deleteStudent(sno);
	}
	
	//其他方法
}
