package com.example.Registrationdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

    private String name;
    private String email;
    private String dob;
    private String gender;
    private String qualification;
    private String mobile;
    private String guardianName;
    private String guardianOccupation;
    private String guardianMobile;
    private String ChooseYourCourse;
    private String TrainingMode;
    private String ScopeIndiaLocation;
    private String preferredTiming;
    private String address;
    private String country;
    private String state;
    private String city;
    private String pin;

    private String username;
    private String password;
    private String otp;
    private int verified;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public int getVerified() {
        return verified;
    }

    public void setVerified(int verified) {
        this.verified = verified;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrainingMode() {
        return TrainingMode;
    }

    public void setTrainingMode(String trainingMode) {
        TrainingMode = trainingMode;
    }

    public String getChooseYourCourse() {
        return ChooseYourCourse;
    }

    public void setChooseYourCourse(String chooseYourCourse) {
        ChooseYourCourse = chooseYourCourse;
    }

    public String getGuardianMobile() {
        return guardianMobile;
    }

    public void setGuardianMobile(String guardianMobile) {
        this.guardianMobile = guardianMobile;
    }

    public String getGuardianOccupation() {
        return guardianOccupation;
    }

    public void setGuardianOccupation(String guardianOccupation) {
        this.guardianOccupation = guardianOccupation;
    }

    public String getGuardianName() {
        return guardianName;
    }

    public void setGuardianName(String guardianName) {
        this.guardianName = guardianName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPreferredTiming() {
        return preferredTiming;
    }

    public void setPreferredTiming(String preferredTiming) {
        this.preferredTiming = preferredTiming;
    }

    public String getScopeIndiaLocation() {
        return ScopeIndiaLocation;
    }

    public void setScopeIndiaLocation(String scopeIndiaLocation) {
        ScopeIndiaLocation = scopeIndiaLocation;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

