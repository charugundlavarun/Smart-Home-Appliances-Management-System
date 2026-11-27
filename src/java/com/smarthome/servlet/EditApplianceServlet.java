package com.smarthome.servlet;

import com.smarthome.dao.ApplianceDAO;
import com.smarthome.model.Appliance;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/editAppliance")
public class EditApplianceServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        int id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("appliance", new ApplianceDAO().getApplianceById(id));
        request.getRequestDispatcher("editAppliance.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        Appliance a = new Appliance();
        a.setApplianceId(Integer.parseInt(request.getParameter("id")));
        a.setName(request.getParameter("name"));
        a.setType(request.getParameter("type"));
        a.setRoom(request.getParameter("room"));
        try {
            a.setPowerRatingWatts(Double.parseDouble(request.getParameter("powerRating")));
        } catch (NumberFormatException e) {
            a.setPowerRatingWatts(0);
        }
        new ApplianceDAO().updateAppliance(a);
        response.sendRedirect("appliances");
    }
}