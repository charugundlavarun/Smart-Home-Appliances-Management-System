<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<% if (session.getAttribute("user") == null) { response.sendRedirect("login.jsp"); return; } %>
<!DOCTYPE html>
<html>
<head><title>Add Appliance</title><link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"></head>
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
    <h4>Add New Appliance</h4>
    <form action="addAppliance" method="post" class="card p-4 shadow-sm">
        <div class="mb-3"><label class="form-label">Name</label><input type="text" name="name" class="form-control" required></div>
        <div class="mb-3"><label class="form-label">Type</label>
            <select name="type" class="form-select"><option>Light</option><option>Fan</option><option>AC</option><option>Television</option><option>Refrigerator</option><option>Other</option></select>
        </div>
        <div class="mb-3"><label class="form-label">Room</label>
            <select name="room" class="form-select"><option>Living Room</option><option>Bedroom</option><option>Kitchen</option><option>Bathroom</option></select>
        </div>
        <div class="mb-3"><label class="form-label">Power Rating (Watts)</label><input type="number" step="0.1" name="powerRating" class="form-control" required></div>
        <button type="submit" class="btn btn-primary">Save Appliance</button>
        <a href="appliances" class="btn btn-link">Cancel</a>
    </form>
</div>
</body>
</html>