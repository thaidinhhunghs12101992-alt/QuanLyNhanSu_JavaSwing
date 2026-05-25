package com.qlns.model;

public class Employee {
    private String id;
    private String fullName;
    private String birthDate;
    private String gender;
    private String phone;
    private String email;
    private String address;
    private String departmentId;
    private String positionId;
    private String startDate;
    private String status;
    private double baseSalary;

    public Employee(String id, String fullName, String birthDate, String gender, String phone,
                    String email, String address, String departmentId, String positionId,
                    String startDate, String status, double baseSalary) {
        this.id = id;
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.departmentId = departmentId;
        this.positionId = positionId;
        this.startDate = startDate;
        this.status = status;
        this.baseSalary = baseSalary;
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getBirthDate() { return birthDate; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getDepartmentId() { return departmentId; }
    public String getPositionId() { return positionId; }
    public String getStartDate() { return startDate; }
    public String getStatus() { return status; }
    public double getBaseSalary() { return baseSalary; }

    public void setId(String id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }
    public void setPositionId(String positionId) { this.positionId = positionId; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public void setStatus(String status) { this.status = status; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }
}
