package com.bloodbank.servlets;

import java.io.*;
import java.sql.*;
import com.bloodbank.dao.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ViewStockServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><head><title>Blood Stock</title></head><body>");
        out.println("<h2>Available Blood Stock</h2>");
        out.println("<table border='1'><tr><th>Blood Group</th><th>Units Available</th></tr>");

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM BloodStock"); // Table name matches DB

            while (rs.next()) {
                out.println("<tr><td>" + rs.getString("blood_group") + "</td><td>"
                        + rs.getInt("units") + "</td></tr>"); // Column name matches DB
            }

            out.println("</table>");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error Occurred: " + e.getMessage() + "</h3>");
        }

        out.println("</body></html>");
    }
}
