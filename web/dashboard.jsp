<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<% if (session.getAttribute("user") == null) { response.sendRedirect("login.jsp"); return; } %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.0/dist/chart.umd.min.js"></script>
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
    <h3>Welcome, ${sessionScope.fullName} <span class="badge bg-secondary">${sessionScope.role}</span></h3>
    <div class="row mt-4 g-3">
        <div class="col-md-3"><div class="card text-center shadow-sm"><div class="card-body"><h6 class="text-muted">Total</h6><h2>${total}</h2></div></div></div>
        <div class="col-md-3"><div class="card text-center shadow-sm"><div class="card-body"><h6 class="text-muted">ON</h6><h2 class="text-success">${onCount}</h2></div></div></div>
        <div class="col-md-3"><div class="card text-center shadow-sm"><div class="card-body"><h6 class="text-muted">OFF</h6><h2 class="text-danger">${offCount}</h2></div></div></div>
        <div class="col-md-3"><div class="card text-center shadow-sm"><div class="card-body"><h6 class="text-muted">Est. Monthly Cost</h6><h2>₹<%= String.format("%.2f", (Double) request.getAttribute("estimatedCost")) %></h2></div></div></div>
    </div>
    <div class="row mt-4"><div class="col-md-5"><canvas id="statusChart" height="220"></canvas></div></div>
</div>
<script>
new Chart(document.getElementById('statusChart'), {
    type: 'doughnut',
    data: { labels: ['ON','OFF'], datasets: [{ data: [${onCount}, ${offCount}], backgroundColor: ['#28a745','#dc3545'] }] },
    options: { plugins: { title: { display: true, text: 'Appliance Status' } } }
});
</script>
</body>
</html>