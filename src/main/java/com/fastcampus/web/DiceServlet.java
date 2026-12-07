package com.fastcampus.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/dice")
public class DiceServlet extends HttpServlet {
	int a,b;
	boolean flag=false;
	public void service(HttpServletRequest request,HttpServletResponse response) throws IOException{
		a=(int)(Math.random()*6)+1;
		b=(int)(Math.random()*6)+1;
		
		for(;;) {
			if(a!=b) {
				break;
			}else {
				b=(int)(Math.random()*6)+1;
			}
		}
		PrintWriter out= response.getWriter();
		out.println("<HTML>");
		out.println("<BODY>");
		out.println("<image src=dice\\dice"+a+".jpg>");
		out.println("<image src=dice\\dice"+b+".jpg>");
		out.println("</BODY>"); 
		out.println("</HTML>");
		
	}
}
