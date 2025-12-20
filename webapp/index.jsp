<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pet Adoption System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>
    <!-- Navigation -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/home">
                <i class="fas fa-paw"></i> Pet Adoption System
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/home">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/pets">Browse Pets</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/shelters">Shelters</a>
                    </li>
                    <c:choose>
                        <c:when test="${not empty sessionScope.userId}">
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/applications?action=myApplications">My Applications</a>
                            </li>
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle" href="#" id="userDropdown" role="button" data-bs-toggle="dropdown">
                                    <i class="fas fa-user"></i> ${sessionScope.userName}
                                </a>
                                <ul class="dropdown-menu">
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/users?action=view&id=${sessionScope.userId}">Profile</a></li>
                                    <li><hr class="dropdown-divider"></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/logout">Logout</a></li>
                                </ul>
                            </li>
                        </c:when>
                        <c:otherwise>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/login">Login</a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/register">Register</a>
                            </li>
                        </c:otherwise>
                    </c:choose>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Hero Section -->
    <div class="hero-section bg-light py-5">
        <div class="container text-center">
            <h1 class="display-4 fw-bold">Find Your Perfect Companion</h1>
            <p class="lead">Give a loving home to pets waiting for adoption</p>
            <a href="${pageContext.request.contextPath}/pets" class="btn btn-primary btn-lg mt-3">
                <i class="fas fa-search"></i> Browse Available Pets
            </a>
        </div>
    </div>

    <!-- Featured Pets Section -->
    <div class="container my-5">
        <h2 class="text-center mb-4">Available Pets</h2>
        <div class="row">
            <c:forEach var="pet" items="${pets}" begin="0" end="5">
                <div class="col-md-4 mb-4">
                    <div class="card h-100 shadow-sm">
                        <div class="card-body">
                            <h5 class="card-title">
                                <i class="fas fa-${pet.species == 'Dog' ? 'dog' : 'cat'}"></i> ${pet.name}
                            </h5>
                            <p class="card-text">
                                <strong>Breed:</strong> ${pet.breed}<br>
                                <strong>Age:</strong> ${pet.age} years<br>
                                <strong>Gender:</strong> ${pet.gender}<br>
                                <strong>Size:</strong> ${pet.size}
                            </p>
                            <p class="card-text text-muted">${pet.description}</p>
                            <span class="badge bg-success">${pet.adoptionStatus}</span>
                        </div>
                        <div class="card-footer bg-transparent">
                            <a href="${pageContext.request.contextPath}/pets?action=view&id=${pet.petId}" class="btn btn-outline-primary btn-sm">
                                View Details
                            </a>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
        
        <div class="text-center mt-4">
            <a href="${pageContext.request.contextPath}/pets" class="btn btn-primary">
                View All Pets <i class="fas fa-arrow-right"></i>
            </a>
        </div>
    </div>

    <!-- Statistics Section -->
    <div class="bg-primary text-white py-5">
        <div class="container">
            <div class="row text-center">
                <div class="col-md-4">
                    <h2><i class="fas fa-paw"></i></h2>
                    <h3>${totalPets}</h3>
                    <p>Pets Available</p>
                </div>
                <div class="col-md-4">
                    <h2><i class="fas fa-heart"></i></h2>
                    <h3>500+</h3>
                    <p>Successful Adoptions</p>
                </div>
                <div class="col-md-4">
                    <h2><i class="fas fa-home"></i></h2>
                    <h3>20+</h3>
                    <p>Partner Shelters</p>
                </div>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer class="bg-dark text-white py-4 mt-5">
        <div class="container text-center">
            <p>&copy; 2025 Pet Adoption System. All rights reserved.</p>
            <p>
                <a href="#" class="text-white me-3"><i class="fab fa-facebook"></i></a>
                <a href="#" class="text-white me-3"><i class="fab fa-twitter"></i></a>
                <a href="#" class="text-white"><i class="fab fa-instagram"></i></a>
            </p>
        </div>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>
