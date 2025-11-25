-- Drop database if exists and create fresh
DROP DATABASE IF EXISTS pet_adoption;
CREATE DATABASE pet_adoption;
USE pet_adoption;

-- Table: shelters
CREATE TABLE shelters (
    shelter_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL,
    city VARCHAR(50) NOT NULL,
    state VARCHAR(50) NOT NULL,
    zip_code VARCHAR(10) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    capacity INT NOT NULL,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: users
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(15) NOT NULL,
    address VARCHAR(255) NOT NULL,
    city VARCHAR(50) NOT NULL,
    state VARCHAR(50) NOT NULL,
    zip_code VARCHAR(10) NOT NULL,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: pets
CREATE TABLE pets (
    pet_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    species VARCHAR(30) NOT NULL,
    breed VARCHAR(50) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(10) NOT NULL,
    size VARCHAR(20) NOT NULL,
    color VARCHAR(30) NOT NULL,
    description TEXT,
    adoption_status VARCHAR(20) NOT NULL DEFAULT 'Available',
    shelter_id INT NOT NULL,
    date_added TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (shelter_id) REFERENCES shelters(shelter_id) ON DELETE CASCADE,
    CONSTRAINT chk_adoption_status CHECK (adoption_status IN ('Available', 'Pending', 'Adopted')),
    CONSTRAINT chk_gender CHECK (gender IN ('Male', 'Female', 'Unknown')),
    CONSTRAINT chk_age CHECK (age >= 0)
);

-- Table: applications
CREATE TABLE applications (
    application_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    pet_id INT NOT NULL,
    application_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) NOT NULL DEFAULT 'Pending',
    message TEXT,
    reviewed_date TIMESTAMP NULL,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (pet_id) REFERENCES pets(pet_id) ON DELETE CASCADE,
    CONSTRAINT chk_status CHECK (status IN ('Pending', 'Approved', 'Rejected'))
);

-- Table: interactions
CREATE TABLE interactions (
    interaction_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    pet_id INT NOT NULL,
    interaction_type VARCHAR(30) NOT NULL,
    interaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    notes TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (pet_id) REFERENCES pets(pet_id) ON DELETE CASCADE,
    CONSTRAINT chk_interaction_type CHECK (interaction_type IN ('View', 'Favorite', 'Inquiry', 'Visit'))
);

-- Indexes for performance
CREATE INDEX idx_pet_status ON pets(adoption_status);
CREATE INDEX idx_pet_shelter ON pets(shelter_id);
CREATE INDEX idx_application_user ON applications(user_id);
CREATE INDEX idx_application_pet ON applications(pet_id);
CREATE INDEX idx_application_status ON applications(status);
CREATE INDEX idx_interaction_user ON interactions(user_id);
CREATE INDEX idx_interaction_pet ON interactions(pet_id);

-- Sample data
INSERT INTO shelters (name, address, city, state, zip_code, phone, email, capacity) VALUES
('Happy Paws Shelter', '123 Main Street', 'Los Angeles', 'California', '90001', '555-0101', 'contact@happypaws.com', 50),
('Rescue Center', '456 Oak Avenue', 'San Francisco', 'California', '94102', '555-0102', 'info@rescuecenter.com', 75);

INSERT INTO users (first_name, last_name, email, phone, address, city, state, zip_code) VALUES
('John', 'Doe', 'john.doe@email.com', '555-1001', '789 Elm Street', 'Los Angeles', 'California', '90002'),
('Jane', 'Smith', 'jane.smith@email.com', '555-1002', '321 Pine Road', 'San Francisco', 'California', '94103');

INSERT INTO pets (name, species, breed, age, gender, size, color, description, adoption_status, shelter_id) VALUES
('Max', 'Dog', 'Labrador Retriever', 2, 'Male', 'Large', 'Yellow', 'Friendly and energetic dog, great with kids', 'Available', 1),
('Luna', 'Cat', 'Siamese', 1, 'Female', 'Small', 'Cream', 'Quiet and affectionate cat', 'Available', 1),
('Rocky', 'Dog', 'German Shepherd', 4, 'Male', 'Large', 'Black and Tan', 'Loyal and protective', 'Available', 2);

INSERT INTO applications (user_id, pet_id, status, message) VALUES
(1, 1, 'Pending', 'I have a large backyard and love dogs');

INSERT INTO interactions (user_id, pet_id, interaction_type, notes) VALUES
(1, 1, 'View', 'Interested in adopting'),
(2, 2, 'Favorite', 'Love this cat');
