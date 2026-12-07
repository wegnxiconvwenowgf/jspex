package com.fastcampus.web;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/info")
public class LoginServlet extends HttpServlet {
	public void service(HttpServletRequest request,HttpServletResponse response) throws IOException {
		if(request.getParameter("id").equals("asdf")||request.getParameter("pwd").equals("1234")) {
			try {
				request.getRequestDispatcher("/info.jsp").forward(request, response);
			} catch (ServletException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}else {
			response.sendRedirect(request.getContextPath()+"/login.html");
		}
	}
}
//2. 서블릿에서 나눠서 id와 pwd가 일치하면 포워드. 실패하면 리다이렉트로 원래대로 돌아감