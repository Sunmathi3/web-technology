package com.bloodbank.servlets;
import java.io.*;
import java.sql.*;

import com.bloodbank.dao.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SearchDonorServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String blood = req.getParameter("blood");

        out.println("<h2>Donors with Blood Group: " + blood + "</h2>");
        out.println("<table border='1'><tr><th>Name</th><th>Contact</th><th>City</th></tr>");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT donor_name, contact, city FROM donors WHERE blood_group = ?");
            ps.setString(1, blood);
            ResultSet rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                out.println("<tr><td>" + rs.getString("donor_name") + "</td><td>"
                        + rs.getString("contact") + "</td><td>"
                        + rs.getString("city") + "</td></tr>");
            }

            if (!found)
                out.println("<tr><td colspan='3'>No donors found</td></tr>");

            out.println("</table>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
