package com.petadoption.model;

import java.sql.Timestamp;

public class Pet {
    private int petId;
    private String name;
    private String species;
    private String breed;
    private int age;
    private String gender;
    private String size;
    private String color;
    private String description;
    private String adoptionStatus;
    private int shelterId;
    private Timestamp dateAdded;

    public Pet() {
    }

    public Pet(int petId, String name, String species, String breed, int age, String gender,
               String size, String color, String description, String adoptionStatus, 
               int shelterId, Timestamp dateAdded) {
        this.petId = petId;
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.size = size;
        this.color = color;
        this.description = description;
        this.adoptionStatus = adoptionStatus;
        this.shelterId = shelterId;
        this.dateAdded = dateAdded;
    }

    public Pet(String name, String species, String breed, int age, String gender,
               String size, String color, String description, String adoptionStatus, int shelterId) {
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.size = size;
        this.color = color;
        this.description = description;
        this.adoptionStatus = adoptionStatus;
        this.shelterId = shelterId;
    }

    public int getPetId() {
        return petId;
    }

    public void setPetId(int petId) {
        this.petId = petId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAdoptionStatus() {
        return adoptionStatus;
    }

    public void setAdoptionStatus(String adoptionStatus) {
        this.adoptionStatus = adoptionStatus;
    }

    public int getShelterId() {
        return shelterId;
    }

    public void setShelterId(int shelterId) {
        this.shelterId = shelterId;
    }

    public Timestamp getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(Timestamp dateAdded) {
        this.dateAdded = dateAdded;
    }

    @Override
    public String toString() {
        return "Pet{" +
                "petId=" + petId +
                ", name='" + name + '\'' +
                ", species='" + species + '\'' +
                ", breed='" + breed + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", size='" + size + '\'' +
                ", color='" + color + '\'' +
                ", description='" + description + '\'' +
                ", adoptionStatus='" + adoptionStatus + '\'' +
                ", shelterId=" + shelterId +
                ", dateAdded=" + dateAdded +
                '}';
    }
}
