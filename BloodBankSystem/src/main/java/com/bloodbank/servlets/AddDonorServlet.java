package com.bloodbank.servlets;

import java.io.*;
import java.sql.*;
import com.bloodbank.dao.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AddDonorServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        String blood = req.getParameter("blood");
        int age = Integer.parseInt(req.getParameter("age"));
        String gender = req.getParameter("gender");
        String contact = req.getParameter("contact");
        String city = req.getParameter("city");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO donors (donor_name, blood_group, age, gender, contact, city) VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, blood);
            ps.setInt(3, age);
            ps.setString(4, gender);
            ps.setString(5, contact);
            ps.setString(6, city);

            int i = ps.executeUpdate();
            if (i > 0)
                out.println("<h3>Donor Registered Successfully!</h3>");
            else
                out.println("<h3>Failed to Register Donor!</h3>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
