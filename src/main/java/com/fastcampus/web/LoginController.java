package com.fastcampus.web;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.websocket.Session;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	public void service(HttpServletRequest request,HttpServletResponse response) throws IOException {
		if(request.getParameter("id").equals("asdf")&&request.getParameter("pwd").equals("1234")) {
			
			
			
			try {//일치시
				request.getSession().setAttribute("id", "asdf");
				request.getSession().setAttribute("pwd", "1234");
				request.getSession().setMaxInactiveInterval(30);
				request.getRequestDispatcher("/boardList.jsp").forward(request, response);
			} catch (ServletException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}else {//불일치
			response.sendRedirect(request.getContextPath()+"/loginForm.jsp");
		}
	}

}
