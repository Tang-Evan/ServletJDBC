package com.phctw.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.phctw.bean.Student;
import com.phctw.dao.StudentDao;
import com.phctw.service.StudentServiceImpl;

/**
 * Servlet implementation class StudentSelectServlet
 */
@WebServlet("/StudentSelectServlet")
public class StudentSelectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentSelectServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		StudentServiceImpl studentService = new StudentServiceImpl(new StudentDao());
		List<Student> studentLists = studentService.selectStudent();
		//將studentList設置為請求的屬性
		request.setAttribute("studentLists", studentLists);
		//轉發到JSP頁面
		RequestDispatcher dispatcher = request.getRequestDispatcher("/showStudent.jsp");
		dispatcher.forward(request, response);
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
