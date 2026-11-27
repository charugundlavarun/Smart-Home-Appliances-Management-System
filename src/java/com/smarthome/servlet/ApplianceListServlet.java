package com.smarthome.servlet;

import com.smarthome.dao.ApplianceDAO;
import com.smarthome.model.Appliance;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/appliances")
public class ApplianceListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        String room = request.getParameter("room");
        List<Appliance> applianceList = new ApplianceDAO().getAllAppliances(room);
        request.setAttribute("applianceList", applianceList);
        request.getRequestDispatcher("applianceList.jsp").forward(request, response);
    }
}