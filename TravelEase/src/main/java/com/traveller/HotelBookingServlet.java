package com.traveller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

public class HotelBookingServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


    	    String hotelName     = request.getParameter("hotel_name");
    	    String hotelLocation = request.getParameter("hotel_location");
    	    String pricePerNight = request.getParameter("price_per_night");
    	    String firstName     = request.getParameter("first_name");
    	    String lastName      = request.getParameter("last_name");
    	    String email         = request.getParameter("email");
    	    String phone         = request.getParameter("phone");
    	    String checkIn       = request.getParameter("check_in");
    	    String checkOut      = request.getParameter("check_out");
    	    String roomType      = request.getParameter("room_type");

    	    String bookingRef = "TEH-" + (int)(Math.random() * 90000 + 10000);

    	    // If dates are empty set today and tomorrow as default
    	    if (checkIn == null || checkIn.trim().isEmpty()) {
    	        checkIn = java.time.LocalDate.now().toString();
    	    }
    	    if (checkOut == null || checkOut.trim().isEmpty()) {
    	        checkOut = java.time.LocalDate.now().plusDays(2).toString();
    	    }

    	    try {
    	        Connection con = DBConnection.getConnection();
    	        String sql = "INSERT INTO hotel_bookings (hotel_name, hotel_location, price_per_night, first_name, last_name, email, phone, check_in, check_out, room_type, booking_ref) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
    	        PreparedStatement ps = con.prepareStatement(sql);
    	        ps.setString(1, hotelName);
    	        ps.setString(2, hotelLocation);
    	        ps.setString(3, pricePerNight);
    	        ps.setString(4, firstName);
    	        ps.setString(5, lastName);
    	        ps.setString(6, email);
    	        ps.setString(7, phone);
    	        ps.setDate(8, Date.valueOf(checkIn));
    	        ps.setDate(9, Date.valueOf(checkOut));
    	        ps.setString(10, roomType);
    	        ps.setString(11, bookingRef);
    	        ps.executeUpdate();
    	        con.close();

    	        response.setContentType("text/plain");
    	        response.getWriter().write(bookingRef);

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	        response.setContentType("text/plain");
    	        response.getWriter().write("ERROR");
    	    }
  
    }
}