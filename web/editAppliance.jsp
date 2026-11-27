<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.smarthome.model.Appliance" %>
<% if (session.getAttribute("user") == null) { response.sendRedirect("login.jsp"); return; }
   Appliance a = (Appliance) request.getAttribute("appliance"); %>
<!DOCTYPE html>
<html>
<head><title>Edit Appliance</title><link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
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
<div class="container mt-4" style="max-width:500px;">
    <h4>Edit Appliance</h4>
    <form action="editAppliance" method="post" class="card p-4 shadow-sm">
        <input type="hidden" name="id" value="<%= a.getApplianceId() %>">
        <div class="mb-3"><label class="form-label">Name</label><input type="text" name="name" class="form-control" value="<%= a.getName() %>" required></div>
        <div class="mb-3"><label class="form-label">Type</label><input type="text" name="type" class="form-control" value="<%= a.getType() %>"></div>
        <div class="mb-3"><label class="form-label">Room</label><input type="text" name="room" class="form-control" value="<%= a.getRoom() %>"></div>
        <div class="mb-3"><label class="form-label">Power Rating (Watts)</label><input type="number" step="0.1" name="powerRating" class="form-control" value="<%= a.getPowerRatingWatts() %>" required></div>
        <button type="submit" class="btn btn-primary">Update Appliance</button>
        <a href="appliances" class="btn btn-link">Cancel</a>
    </form>
</div>
</body>
</html>