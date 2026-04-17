package com.traveller;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class TripServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
    throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int user_id = (int) session.getAttribute("user_id");
        String destination = request.getParameter("destination");

        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO trips(user_id, destination) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, user_id);
            ps.setString(2, destination);
            ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Redirect to correct destination page
        response.sendRedirect(getPage(destination));
    }

    private String getPage(String destination) {
        if (destination == null) return "dashboard.html";
        switch (destination.toLowerCase()) {
            case "goa, india":        return "goa.html";
            case "kerala, india":     return "kerala.html";
            case "manali, india":     return "manali.html";
            case "bali, indonesia":   return "bali.html";
            case "bangkok, thailand": return "bangkok.html";
            case "tokyo, japan":      return "tokyo.html";
            default:                  return "plantrip.html";
        }
    }
}