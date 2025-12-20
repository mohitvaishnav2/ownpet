// Main JavaScript for Pet Adoption System

// Initialize on page load
document.addEventListener('DOMContentLoaded', function() {
    initializeAlerts();
    initializeFormValidation();
    loadPetsAsync();
});

// Auto-dismiss alerts after 5 seconds
function initializeAlerts() {
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        setTimeout(() => {
            const bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        }, 5000);
    });
}

// Form Validation Enhancement
function initializeFormValidation() {
    const forms = document.querySelectorAll('.needs-validation');
    Array.from(forms).forEach(form => {
        form.addEventListener('submit', event => {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();
            }
            form.classList.add('was-validated');
        }, false);
    });
}

// AJAX Pet Loading (Innovation Feature)
function loadPetsAsync() {
    const petListContainer = document.getElementById('petList');
    if (!petListContainer) return;

    const loadingSpinner = document.createElement('div');
    loadingSpinner.className = 'spinner';
    
    // Show loading indicator
    if (petListContainer.children.length === 0) {
        petListContainer.appendChild(loadingSpinner);
        
        // Fetch pets via AJAX
        fetch('/pets?action=json')
            .then(response => response.json())
            .then(pets => {
                petListContainer.innerHTML = '';
                renderPets(pets, petListContainer);
            })
            .catch(error => {
                console.error('Error loading pets:', error);
                petListContainer.innerHTML = '<div class="alert alert-danger">Failed to load pets</div>';
            });
    }
}

// Render pets dynamically
function renderPets(pets, container) {
    pets.forEach(pet => {
        const petCard = createPetCard(pet);
        container.appendChild(petCard);
    });
}

// Create pet card element
function createPetCard(pet) {
    const col = document.createElement('div');
    col.className = 'col-md-4 mb-4';
    
    col.innerHTML = `
        <div class="card h-100 shadow-sm">
            <div class="pet-image-placeholder">
                <i class="fas fa-${pet.species === 'Dog' ? 'dog' : 'cat'}"></i>
            </div>
            <div class="card-body">
                <h5 class="card-title">${pet.name}</h5>
                <p class="card-text">
                    <strong>Breed:</strong> ${pet.breed}<br>
                    <strong>Age:</strong> ${pet.age} years<br>
                    <strong>Gender:</strong> ${pet.gender}<br>
                    <strong>Size:</strong> ${pet.size}
                </p>
                <p class="card-text text-muted">${pet.description || ''}</p>
                <span class="badge bg-success">${pet.adoptionStatus}</span>
            </div>
            <div class="card-footer bg-transparent">
                <a href="/pets?action=view&id=${pet.petId}" class="btn btn-outline-primary btn-sm">
                    View Details
                </a>
            </div>
        </div>
    `;
    
    return col;
}

// Search and Filter Function
function filterPets(searchTerm) {
    const petCards = document.querySelectorAll('.pet-card');
    searchTerm = searchTerm.toLowerCase();
    
    petCards.forEach(card => {
        const petName = card.querySelector('.card-title').textContent.toLowerCase();
        const petBreed = card.querySelector('.card-text').textContent.toLowerCase();
        
        if (petName.includes(searchTerm) || petBreed.includes(searchTerm)) {
            card.style.display = 'block';
        } else {
            card.style.display = 'none';
        }
    });
}

// Live Search Implementation
document.addEventListener('DOMContentLoaded', function() {
    const searchInput = document.getElementById('searchInput');
    if (searchInput) {
        searchInput.addEventListener('input', function() {
            filterPets(this.value);
        });
    }
});

// Delete Confirmation
function confirmDelete(entityType, id) {
    if (confirm(`Are you sure you want to delete this ${entityType}?`)) {
        window.location.href = `/${entityType}s?action=delete&id=${id}`;
    }
}

// Show Success Toast
function showToast(message, type = 'success') {
    const toastHTML = `
        <div class="toast align-items-center text-white bg-${type} border-0" role="alert">
            <div class="d-flex">
                <div class="toast-body">
                    ${message}
                </div>
                <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast"></button>
            </div>
        </div>
    `;
    
    const toastContainer = document.getElementById('toastContainer');
    if (toastContainer) {
        toastContainer.innerHTML = toastHTML;
        const toast = new bootstrap.Toast(toastContainer.firstElementChild);
        toast.show();
    }
}

// Handle URL Parameters for Messages
function handleURLMessages() {
    const urlParams = new URLSearchParams(window.location.search);
    const success = urlParams.get('success');
    const error = urlParams.get('error');
    
    if (success) {
        showToast(getSuccessMessage(success), 'success');
    }
    if (error) {
        showToast(getErrorMessage(error), 'danger');
    }
}

function getSuccessMessage(key) {
    const messages = {
        'added': 'Successfully added!',
        'updated': 'Successfully updated!',
        'deleted': 'Successfully deleted!',
        'submitted': 'Application submitted successfully!',
        'registered': 'Registration successful!'
    };
    return messages[key] || 'Operation completed successfully!';
}

function getErrorMessage(key) {
    const messages = {
        'notfound': 'Item not found!',
        'failed': 'Operation failed!',
        'updatefailed': 'Update failed!'
    };
    return messages[key] || 'An error occurred!';
}

// Initialize on load
document.addEventListener('DOMContentLoaded', handleURLMessages);

// Smooth Scroll
document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function (e) {
        e.preventDefault();
        const target = document.querySelector(this.getAttribute('href'));
        if (target) {
            target.scrollIntoView({
                behavior: 'smooth',
                block: 'start'
            });
        }
    });
});
