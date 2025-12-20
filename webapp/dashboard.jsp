<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Pet Adoption System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/WEB-INF/views/navbar.jsp" />

    <div class="container my-5">
        <div class="row">
            <div class="col-12">
                <h1>Welcome, ${sessionScope.userName}!</h1>
                <p class="lead">Your personal pet adoption dashboard</p>
            </div>
        </div>

        <div class="row mt-4">
            <!-- Quick Actions -->
            <div class="col-md-4 mb-4">
                <div class="card shadow h-100">
                    <div class="card-body text-center">
                        <i class="fas fa-paw fa-3x text-primary mb-3"></i>
                        <h5 class="card-title">Browse Pets</h5>
                        <p class="card-text">Find your perfect companion</p>
                        <a href="${pageContext.request.contextPath}/pets" class="btn btn-primary">
                            Browse Now
                        </a>
                    </div>
                </div>
            </div>

            <div class="col-md-4 mb-4">
                <div class="card shadow h-100">
                    <div class="card-body text-center">
                        <i class="fas fa-file-alt fa-3x text-success mb-3"></i>
                        <h5 class="card-title">My Applications</h5>
                        <p class="card-text">Track your adoption requests</p>
                        <a href="${pageContext.request.contextPath}/applications?action=myApplications" class="btn btn-success">
                            View Applications
                        </a>
                    </div>
                </div>
            </div>

            <div class="col-md-4 mb-4">
                <div class="card shadow h-100">
                    <div class="card-body text-center">
                        <i class="fas fa-home fa-3x text-warning mb-3"></i>
                        <h5 class="card-title">Shelters</h5>
                        <p class="card-text">Explore partner shelters</p>
                        <a href="${pageContext.request.contextPath}/shelters" class="btn btn-warning text-white">
                            View Shelters
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <!-- User Info -->
        <div class="row mt-4">
            <div class="col-md-8">
                <div class="card shadow">
                    <div class="card-header bg-primary text-white">
                        <h5 class="mb-0"><i class="fas fa-user"></i> Your Profile</h5>
                    </div>
                    <div class="card-body">
                        <p><strong>Email:</strong> ${sessionScope.userEmail}</p>
                        <p><strong>Account Status:</strong> <span class="badge bg-success">Active</span></p>
                        <a href="${pageContext.request.contextPath}/users?action=view&id=${sessionScope.userId}" 
                           class="btn btn-outline-primary">
                            <i class="fas fa-edit"></i> Edit Profile
                        </a>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card shadow">
                    <div class="card-header bg-info text-white">
                        <h5 class="mb-0"><i class="fas fa-chart-bar"></i> Quick Stats</h5>
                    </div>
                    <div class="card-body">
                        <div class="d-flex justify-content-between mb-2">
                            <span>Applications:</span>
                            <strong>0</strong>
                        </div>
                        <div class="d-flex justify-content-between mb-2">
                            <span>Favorites:</span>
                            <strong>0</strong>
                        </div>
                        <div class="d-flex justify-content-between">
                            <span>Member Since:</span>
                            <strong>Today</strong>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <footer class="bg-dark text-white py-4 mt-5">
        <div class="container text-center">
            <p>&copy; 2025 Pet Adoption System. All rights reserved.</p>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
