package com.phctw.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.phctw.dao.StudentDao;
import com.phctw.service.StudentServiceImpl;

/**
 * Servlet implementation class StudentServlet
 */
@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//獲取前端輸入的學生筆數
		String numStudents = request.getParameter("numStudents");
		try {
			int numberOfStudents = Integer.parseInt(numStudents);
			StudentServiceImpl ssi = new StudentServiceImpl(new StudentDao());
			int success = ssi.insertStudent(numberOfStudents);
			int fail = numberOfStudents - success;
			String results = "成功 " + success + " 筆，" + "失敗 " + fail + " 筆";
			request.setAttribute("results", results);
			
			//轉發到JSP頁面
			RequestDispatcher dispatcher = request.getRequestDispatcher("/insertStudent.jsp");
			dispatcher.forward(request, response);
//			List<Student> sls4 = ssi.selectStudent();
//			for(Student sl4 : sls4) {
//				System.out.println(sl4);
//			}
			
		} catch(NumberFormatException e) {
			e.printStackTrace();
			
		}
		doGet(request, response);
	}

}
