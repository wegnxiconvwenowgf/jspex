package com.fastcampus.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/forture")
public class FortureServlet extends HttpServlet {
	public void service(HttpServletRequest request,HttpServletResponse response) throws IOException{
		String name=request.getParameter("name");
		String age=request.getParameter("age");
		String birth=request.getParameter("birth");
		int forture=
				name.hashCode()+age.hashCode()+birth.hashCode()+
				Calendar.getInstance().getTime().getDay()+
				Calendar.getInstance().getTime().getMonth()+
				Calendar.getInstance().getTime().getYear();
		forture=Math.abs(forture);
		
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter out= response.getWriter();
		out.println("<HTML>");
		out.println("<html lang=\"ko\">");
		out.println("<HEAD>");
		out.println("<meta charset=\"UTF-8\">");
		out.println("</HEAD>");
		out.println("<BODY>");
		out.println(forture);
		switch(forture%3) {
		case 0:
			out.println("good luck. 좋은 운세입니다.");
			break;
		case 1:
			out.println("soso 보통입니다.");
			break;
		case 2:
			out.println("bad luck. 운세가 나쁩니다.");
			break;
		}
		out.println("</BODY>");
		out.println("</HTML>");
	}
}
