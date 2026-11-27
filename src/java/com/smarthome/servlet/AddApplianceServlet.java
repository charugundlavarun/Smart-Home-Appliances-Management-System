package com.smarthome.servlet;

import com.smarthome.dao.ApplianceDAO;
import com.smarthome.model.Appliance;
import com.smarthome.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/addAppliance")
public class AddApplianceServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.getRequestDispatcher("addAppliance.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        User user = (User) session.getAttribute("user");
        Appliance a = new Appliance();
        a.setName(request.getParameter("name"));
        a.setType(request.getParameter("type"));
        a.setRoom(request.getParameter("room"));
        a.setStatus("OFF");
        a.setAddedBy(user.getUserId());
        try {
            a.setPowerRatingWatts(Double.parseDouble(request.getParameter("powerRating")));
        } catch (NumberFormatException e) {
            a.setPowerRatingWatts(0);
        }
        new ApplianceDAO().addAppliance(a);
        response.sendRedirect("appliances");
    }
}