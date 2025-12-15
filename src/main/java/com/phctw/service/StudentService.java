package com.phctw.service;

import java.util.List;
import com.phctw.bean.Student;

public interface StudentService {
	
	public List<Student> selectStudent(); //查詢學生資料

	public Integer insertStudent(int num); //新增學生資料

	public Integer updateStudent(Student student); //更新學生資料

	public Boolean deleteStudent(String sno); //刪除學生資料
	
	//其它方法
}
