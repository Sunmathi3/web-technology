package com.bloodbank.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bloodbank.dao.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RequestBloodServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        String blood = req.getParameter("blood");
        int quantity = Integer.parseInt(req.getParameter("quantity"));
        String contact = req.getParameter("contact");
        String city = req.getParameter("city");

        Connection con = null;
        PreparedStatement psCheck = null;
        PreparedStatement psInsert = null;
        PreparedStatement psUpdate = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();

            psCheck = con.prepareStatement("SELECT units FROM BloodStock WHERE blood_group = ?");
            psCheck.setString(1, blood);
            rs = psCheck.executeQuery();

            if (rs.next()) {
                int availableUnits = rs.getInt("units");

                if (availableUnits >= quantity) {
                    psInsert = con.prepareStatement(
                        "INSERT INTO blood_requests(receiver_name, blood_group, quantity, contact, city) VALUES (?, ?, ?, ?, ?)");
                    psInsert.setString(1, name);
                    psInsert.setString(2, blood);
                    psInsert.setInt(3, quantity);
                    psInsert.setString(4, contact);
                    psInsert.setString(5, city);
                    psInsert.executeUpdate();

                    psUpdate = con.prepareStatement(
                        "UPDATE BloodStock SET units = units - ? WHERE blood_group = ?");
                    psUpdate.setInt(1, quantity);
                    psUpdate.setString(2, blood);
                    psUpdate.executeUpdate();

                    out.println("<h2>Blood request submitted successfully!</h2>");
                } else {
                    out.println("<h2>Not enough stock available.</h2>");
                    out.println("<p>Available units: " + availableUnits + "</p>");
                }
            } else {
                out.println("<h2>Blood group not found in stock.</h2>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (psCheck != null) psCheck.close(); } catch (Exception e) {}
            try { if (psInsert != null) psInsert.close(); } catch (Exception e) {}
            try { if (psUpdate != null) psUpdate.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    }
}