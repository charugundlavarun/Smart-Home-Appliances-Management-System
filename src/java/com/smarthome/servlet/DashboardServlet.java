package com.smarthome.servlet;

import com.smarthome.dao.ApplianceDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        ApplianceDAO dao = new ApplianceDAO();
        request.setAttribute("total", dao.getTotalCount());
        request.setAttribute("onCount", dao.getCountByStatus("ON"));
        request.setAttribute("offCount", dao.getCountByStatus("OFF"));
        request.setAttribute("estimatedCost", dao.getEstimatedMonthlyCost(8.0));
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}