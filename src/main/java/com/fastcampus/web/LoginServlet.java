package com.fastcampus.web;

import java.awt.Checkbox;
import java.io.IOException;
import java.net.CookieHandler;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/info")
public class LoginServlet extends HttpServlet {
	public void service(HttpServletRequest request,HttpServletResponse response) throws IOException {
		//System.out.println(request.getParameter("checkbox"));
		//쿠키관련. 
		Cookie idCookie=new Cookie("id", request.getParameter("id"));
		Cookie pwdCookie=new Cookie("pwd", request.getParameter("pwd"));
		
		if(request.getParameter("checkbox")!=null) {
			response.addCookie(idCookie);
			response.addCookie(pwdCookie);
		}else {
			idCookie.setMaxAge(0);
			pwdCookie.setMaxAge(0);
			response.addCookie(idCookie);
			response.addCookie(pwdCookie);
		}
		//=====================================================================================
		if(request.getParameter("id").equals("asdf")&&request.getParameter("pwd").equals("1234")) {
			
			
			
			try {//일치시
				request.getRequestDispatcher("/info.jsp").forward(request, response);
			} catch (ServletException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}else {//불일치
			response.sendRedirect(request.getContextPath()+"/login.jsp?error=1");
		}
	}
}
//2. 서블릿에서 나눠서 id와 pwd가 일치하면 포워드. 실패하면 리다이렉트로 원래대로 돌아감

//쿠키기억,삭제는 여기서.

//옵션 취소시 쿠키시간을 0초로

//리다렉트시 오류코드를 get으로 보내어 실패했음을 알림