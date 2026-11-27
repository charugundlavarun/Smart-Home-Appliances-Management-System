<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.smarthome.model.Appliance, java.util.List" %>
<% if (session.getAttribute("user") == null) { response.sendRedirect("login.jsp"); return; }
   List<Appliance> applianceList = (List<Appliance>) request.getAttribute("applianceList"); %>
<!DOCTYPE html>
<html>
<head>
    <title>Appliances</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark px-3">
    <a class="navbar-brand" href="dashboard">🏠 Smart Home</a>
    <div class="collapse navbar-collapse">
        <ul class="navbar-nav me-auto">
            <li class="nav-item"><a class="nav-link" href="dashboard">Dashboard</a></li>
            <li class="nav-item"><a class="nav-link" href="appliances">Appliances</a></li>
        </ul>
        <span class="navbar-text me-3 text-light">${sessionScope.fullName}</span>
        <a class="btn btn-outline-light btn-sm" href="logout">Logout</a>
    </div>
</nav>
<div class="container mt-4">
    <div class="d-flex justify-content-between mb-3">
        <h4>All Appliances</h4>
        <a href="addAppliance" class="btn btn-primary">+ Add New Appliance</a>
    </div>
    <form method="get" action="appliances" class="mb-3">
        <select name="room" class="form-select" style="width:200px" onchange="this.form.submit()">
            <option value="All">All Rooms</option>
            <option>Living Room</option>
            <option>Bedroom</option>
            <option>Kitchen</option>
            <option>Bathroom</option>
        </select>
    </form>
    <table class="table table-hover bg-white shadow-sm">
        <thead class="table-dark"><tr><th>Name</th><th>Type</th><th>Room</th><th>Power (W)</th><th>Status</th><th>Actions</th></tr></thead>
        <tbody>
        <% if (applianceList != null) { for (Appliance a : applianceList) { %>
        <tr>
            <td><%= a.getName() %></td>
            <td><%= a.getType() %></td>
            <td><%= a.getRoom() %></td>
            <td><%= a.getPowerRatingWatts() %></td>
            <td><% if ("ON".equalsIgnoreCase(a.getStatus())) { %><span class="badge bg-success">ON</span><% } else { %><span class="badge bg-secondary">OFF</span><% } %></td>
            <td>
                <a href="toggleStatus?id=<%= a.getApplianceId() %>" class="btn btn-sm btn-outline-primary">Toggle</a>
                <a href="editAppliance?id=<%= a.getApplianceId() %>" class="btn btn-sm btn-outline-warning">Edit</a>
                <a href="deleteAppliance?id=<%= a.getApplianceId() %>" class="btn btn-sm btn-outline-danger" onclick="return confirm('Delete this appliance?');">Delete</a>
            </td>
        </tr>
        <% } } %>
        </tbody>
    </table>
</div>
</body>
</html>