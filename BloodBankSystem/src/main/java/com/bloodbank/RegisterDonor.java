package com.bloodbank;

import java.io.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterDonor extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();	

        out.println("<html><body>");
        out.println("<h2>Welcome to Blood Bank Management System!</h2>");
        out.println("<p>Servlet is working successfully.</p>");
        out.println("</body></html>");
    }
}
