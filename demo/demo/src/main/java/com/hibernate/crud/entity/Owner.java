package com.hibernate.crud.entity;

import com.hibernate.crud.dto.Gender;
import com.hibernate.crud.dto.PetType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Owner {
    @Id
    private int id;

    @Column(name="first_Name",nullable = false)
    private String firstName;

    @Column(name="last_Name",nullable = false)
    private String lastName;

    @Column(name="Gender",nullable = false)
    private Gender gender;

    @Column(name="city",nullable = false)
    private String city;

    @Column(name="state",nullable = false)
    private String state;

    @Column(name = "mobile_number",nullable = false,unique = true,length = 10)
    private String mobilenumber;

    @Column(name="email_id",nullable = false,unique = true)
    private String emailid;

    @Column(name="pet_id",nullable = false)
    private int petid;

    @Column(name="pet_name",nullable = false)
    private String petName;

    @Column(name="pet_birthDate",nullable = false)
    private LocalDate petBirthDate;

    @Column(name="pet_Gender",nullable = false)
    private Gender petGender;

    @Column(name="pet_Type",nullable = false)
    private PetType petType;

    public Owner() {
        this.mobilenumber = mobilenumber;
    }

    public PetType getPetType() {
        return null;
    }

    public void setId(int id) {
    }

    public void setFirstName(String firstName) {
    }

    public void setLastName(String lastName) {
    }

    public void setGender(Gender gender) {
    }

    public void setCity(String city) {
    }

    public void setState(String state) {
    }

    public void setMobileNumber(Object mobileNumber) {
    }

    public void setEmailId(Object emailId) {
    }

    public void setPetId(Object petId) {
    }

    public void setPetName(Object petName) {
    }

    public void setPetBirthDate(LocalDate petBirthDate) {
    }

    public void setPetType(PetType petType) {
    }

    public void setPetGender(Gender petGender) {
    }

    public int getId() {
        return 0;
    }

    public String getFirstName() {
        return "";
    }

    public String getLastName() {
        return "";
    }

    public Gender getGender() {
        return null;
    }

    public String getCity() {
        return "";
    }

    public String getState() {
        return "";
    }

    public String getMobileNumber() {
        return "";
    }

    public String getEmailId() {
        return "";
    }

    public int getPetId() {
        return 0;
    }

    public String getPetName() {
        return "";
    }

    public LocalDate getPetBirthDate() {
        return null;
    }

    public Gender getPetGender() {
        return null;
    }
}
