<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Browse Pets - Pet Adoption System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <div class="container my-4">
        <h2 class="mb-4">Available Pets for Adoption</h2>

        <!-- Filters -->
        <div class="card mb-4">
            <div class="card-body">
                <form id="filterForm" class="row g-3">
                    <div class="col-md-3">
                        <label for="speciesFilter" class="form-label">Species</label>
                        <select class="form-select" id="speciesFilter">
                            <option value="">All</option>
                            <option value="Dog">Dog</option>
                            <option value="Cat">Cat</option>
                        </select>
                    </div>
                    <div class="col-md-3">
                        <label for="sizeFilter" class="form-label">Size</label>
                        <select class="form-select" id="sizeFilter">
                            <option value="">All</option>
                            <option value="Small">Small</option>
                            <option value="Medium">Medium</option>
                            <option value="Large">Large</option>
                        </select>
                    </div>
                    <div class="col-md-3">
                        <label for="genderFilter" class="form-label">Gender</label>
                        <select class="form-select" id="genderFilter">
                            <option value="">All</option>
                            <option value="Male">Male</option>
                            <option value="Female">Female</option>
                        </select>
                    </div>
                    <div class="col-md-3">
                        <label class="form-label">&nbsp;</label>
                        <button type="button" class="btn btn-primary w-100" onclick="applyFilters()">
                            <i class="fas fa-filter"></i> Apply Filters
                        </button>
                    </div>
                </form>
            </div>
        </div>

        <!-- Pet List -->
        <div class="row" id="petList">
            <c:forEach var="pet" items="${pets}">
                <div class="col-md-4 mb-4 pet-card" 
                     data-species="${pet.species}" 
                     data-size="${pet.size}" 
                     data-gender="${pet.gender}">
                    <div class="card h-100 shadow-sm">
                        <div class="card-body">
                            <h5 class="card-title">
                                <i class="fas fa-${pet.species == 'Dog' ? 'dog' : 'cat'}"></i> ${pet.name}
                            </h5>
                            <p class="card-text">
                                <strong>Breed:</strong> ${pet.breed}<br>
                                <strong>Age:</strong> ${pet.age} years<br>
                                <strong>Gender:</strong> ${pet.gender}<br>
                                <strong>Size:</strong> ${pet.size}<br>
                                <strong>Color:</strong> ${pet.color}
                            </p>
                            <p class="card-text text-muted">${pet.description}</p>
                            <span class="badge bg-${pet.adoptionStatus == 'Available' ? 'success' : 'warning'}">
                                ${pet.adoptionStatus}
                            </span>
                        </div>
                        <div class="card-footer bg-transparent">
                            <a href="${pageContext.request.contextPath}/pets?action=view&id=${pet.petId}" 
                               class="btn btn-outline-primary btn-sm">
                                View Details
                            </a>
                            <c:if test="${not empty sessionScope.userId && pet.adoptionStatus == 'Available'}">
                                <button onclick="openApplicationModal(${pet.petId}, '${pet.name}')" 
                                        class="btn btn-primary btn-sm">
                                    <i class="fas fa-heart"></i> Apply
                                </button>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

    <!-- Application Modal -->
    <div class="modal fade" id="applicationModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Submit Adoption Application</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form action="${pageContext.request.contextPath}/applications" method="post">
                    <div class="modal-body">
                        <input type="hidden" name="action" value="submit">
                        <input type="hidden" name="petId" id="modalPetId">
                        
                        <p>You are applying to adopt: <strong id="modalPetName"></strong></p>
                        
                        <div class="mb-3">
                            <label for="message" class="form-label">Why do you want to adopt this pet?</label>
                            <textarea class="form-control" id="message" name="message" rows="4" required></textarea>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary">Submit Application</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function applyFilters() {
            const species = document.getElementById('speciesFilter').value;
            const size = document.getElementById('sizeFilter').value;
            const gender = document.getElementById('genderFilter').value;
            
            document.querySelectorAll('.pet-card').forEach(card => {
                const show = (
                    (!species || card.dataset.species === species) &&
                    (!size || card.dataset.size === size) &&
                    (!gender || card.dataset.gender === gender)
                );
                card.style.display = show ? 'block' : 'none';
            });
        }

        function openApplicationModal(petId, petName) {
            document.getElementById('modalPetId').value = petId;
            document.getElementById('modalPetName').textContent = petName;
            new bootstrap.Modal(document.getElementById('applicationModal')).show();
        }
    </script>
</body>
</html>
